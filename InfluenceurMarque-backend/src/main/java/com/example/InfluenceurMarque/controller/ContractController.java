package com.example.InfluenceurMarque.controller;

import com.example.InfluenceurMarque.dto.ContractDto;
import com.example.InfluenceurMarque.service.ContractService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/contract")
@CrossOrigin(value = "http://localhost:4200", allowCredentials = "true")
public class ContractController {
    @Autowired
    private ContractService contractService;

    @GetMapping("/allContracts")
    public List<ContractDto> allContracts() throws Exception {
        return contractService.getAll();
    }

    @GetMapping("/showContract/{id}")
    public ContractDto getContract(@PathVariable Long id) throws Exception {
        return contractService.get(id);
    }

    @PostMapping("/addContract")
    public void save(@RequestBody ContractDto contractDTO) throws Exception {
        contractDTO.setCreated_at(LocalDateTime.now());
        contractService.add(contractDTO);
    }

    @PostMapping("/addContracts")
    public void addContractList(@RequestBody List<ContractDto> contractDTOList) throws Exception {
        for (ContractDto dto :contractDTOList) {
            dto.setCreated_at(LocalDateTime.now());
        }
        contractService.addList(contractDTOList);
    }

    @PutMapping("/updateContract/{idContract}")
    public ContractDto updateContract(@RequestBody ContractDto newContractDTO, @PathVariable Long idContract) throws Exception {
        return contractService.update(newContractDTO,idContract);
    }

    @DeleteMapping("/deleteContract/{idContract}")
    public void deleteContract(@PathVariable Long idContract) throws Exception {
        contractService.delete(idContract);
    }

    @GetMapping("/userContract/{userId}")
    public ResponseEntity<List<ContractDto>> getContractsByUserId(@PathVariable Long userId) {
        try {
            List<ContractDto> contracts = contractService.getContractsByUserId(userId);
            if (contracts.isEmpty()) {
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.ok(contracts);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
