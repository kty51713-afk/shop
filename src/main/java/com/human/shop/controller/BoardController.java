package com.human.shop.controller;

import java.io.File;
import java.util.List;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.human.shop.service.BoardService;
import com.human.shop.vo.BoardVO;
import com.human.shop.vo.PageVO;

import lombok.AllArgsConstructor;



@Controller
@AllArgsConstructor
public class BoardController {
    
    //@Autowired
    private final BoardService boardservice;
    
    @GetMapping("/boards")
    public String Boards(
        @ModelAttribute PageVO pagevo, Model model) {
            pagevo.toString();
            //System.out.println("page:"+pagevo.getPage());
            //System.out.println("offset:"+pagevo.getOffset());
        //데이터 베이스로부터 데이터를 가져오는 작업이 필요하다
        //컨트롤러는 데이터베이스에서 자료를 가져오는 책임이 없다.
        //서비스 레이어에게 요청을 한다.
        //데이터 베이스로부터 총 글의 수를 가져온다.
        int totalCount=boardservice.getCount();
        pagevo.pageInfo(totalCount);
        System.out.println(pagevo.toString());

        List<BoardVO> boardlist = boardservice.getBoardList(pagevo);
        //컨트롤러가 서비스에 요청하고 서비스는 매퍼 레이어에 요청
        //컨트롤러가 그 데이터를 받았다.
        //컨트롤러는 클라이언트 요청 매핑 > 서비스단 > 뷰를 지정
        //즉, boardlist를 뷰에게 넘긴다. 필요한 객체는 Model
        model.addAttribute("boards", boardlist);

        model.addAttribute("pagevo", pagevo);
        return "board/list";
    }
    
    @PostMapping("/boards")
    public String insertBoard(
        @ModelAttribute BoardVO boardvo,
        @RequestParam("files") MultipartFile[] files
    ) {
        //@RequestParam 변수 한 개씩 받을 때 사용
        //@ModelAttribute vo객체로 받는다.. 
        //MultipartFile 첨부파일의 메타데이터 정보를 저장하는 객체
        // 파라미터 변수명과
        // vo의 변수명이 같으면 자동으로 매핑해 준다.
        // 글쓰기 화면에서 writer, title, content가 입력되면
        // 세 개의 정보를 boardvo변수로 받겠다. 예전 DTO의 개념
        // System.out.println(boardvo.toString());
        boardservice.insertBoard(boardvo,files);
        // for(MultipartFile f:files){
        //     System.out.println(f.getOriginalFilename());
        //     System.out.println(f.getSize());
        // }
        System.out.println("DB성공");
        return "redirect:/boards";
    }
    
    @GetMapping("/boards/write")
    public String BoardsWrite() {
        //@RequestParam 어노테이션은 클라이언트가 보낸 파라미터를 받는다
        //여기서는 필요없어서 삭제
        return "board/write";  //뷰이름
    }

    //삭제
    //클라이언트가 /boards/delete?id=30으로 보냈다면 queryString방식->RequestParam으로 받음
    @GetMapping("/boards/delete/{id}")  //매개변수를 pathvariable 방식으로 받아야 한다
    public String deleteBoard(@PathVariable("id") Long id) {
        //아래처럼 고민하는 이유가 3layer로 설계했기 때문에..
        //고민 : 서비스단에 요청해야 하는가?
        // 극단적으로 말하면 컨트롤러는 매퍼가 있는지 몰라도 된다.
        //클라이언트는 글 삭제를 요청, 데이터 베이스 삭제 역할은 mapper
        //결론 : 서비스 단에 요청해야 한다.
        boardservice.deleteBoard(id);
        return "redirect:/boards";    //다시 리퀘스트 요청, 컨트롤러로 요청, 뷰 이름 아님
        // 기술적으로 표현한다면 뷰리졸브, 이는 뷰의 이름으로 매핑+재요청하는 기능
        // 뷰리졸브는 redirect를 보고 다시 request를 요청하는 것으로 알고 있자.
    }

    @GetMapping("/boards/{id}")
    public String detailBoard(@PathVariable("id") Long id, Model model) {
        //클라이언트가 id를 보내야 하는 이유는
        // 서비스가 글 자세히 보기이기 때문
        // boardservice.detailBoard(id);
        model.addAttribute("board", boardservice.detailBoard(id));

        return "board/detail";
    }

    @GetMapping("/boards/edit/{id}")
    public String getBoardEdit(@PathVariable("id") Long id, Model model) {
        //클라이언트가 보낸 id값으로 데이터베이스 튜플 가져와야 함
        model.addAttribute("board",
                             boardservice.detailBoard(id));
        return "board/edit";
    }

    @PostMapping("/boards/update")
    public String boardUpdate(@ModelAttribute BoardVO boardvo) {
        boardservice.updateBoard(boardvo);
        return "redirect:/boards";
    }
    
    @ResponseBody
    @GetMapping("/download/{filename}")
    public ResponseEntity<Resource> downLoadFile(@PathVariable("filename") String filename) {
        String uploadDir = "C:\\upload";
        File file = new File(uploadDir, filename);

        if (!file.exists() || !file.isFile()) {
            return ResponseEntity.notFound().build();
        }
        Resource resource = new FileSystemResource(file);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + filename + "\"")
                .body(resource);
    }
    
    
    
    
    
}
