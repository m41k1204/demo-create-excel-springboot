package com.example.demo.appuser.application;


import com.example.demo.appuser.domain.AppUser;
import com.example.demo.appuser.domain.AppUserService;
import com.example.demo.appuser.dto.AppUserCreationDTO;
import com.example.demo.appuser.dto.AppUserResponseDTO;
import com.example.demo.exportdata.domain.ExportDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("user")
@RequiredArgsConstructor
public class AppUserController {

    private final AppUserService appUserService;
    private final ExportDataService exportDataService;

    @PostMapping
    public ResponseEntity<AppUser> createAppUser(@RequestBody AppUserCreationDTO appUser) {
        AppUser user = appUserService.create(appUser);
        return ResponseEntity.status(201).body(user);
    }

    @GetMapping
    public ResponseEntity<AppUserResponseDTO> getAllAppUsers() {
        return ResponseEntity.ok(appUserService.findAll());
    }

    @GetMapping("/export-data")
    public ResponseEntity<byte[]> exportData() {
        byte[] users = exportDataService.exportData();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
        headers.add("Content-Disposition", "attachment; filename=users.xlsx");
        return ResponseEntity.ok().headers(headers).body(users);
    }

}
