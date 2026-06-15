package com.demo.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
@Schema(
        name = "Accounts",
        description = "Schema to hold Account information"
)
public class AccountsDto {

    @NotEmpty
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Account number must be of 10 digits")
    @Schema(
            description = "Account number of the customer"
    )
    private Long accountNumber;


    @Schema(
            description = "Account type of customer"
    )
    @NotEmpty(message = "AccountType can not be null or empty")
    private String accountType;

    @Schema(
            description = "Address of the branch"
    )
    @NotEmpty(message = "BranchAddress can not be null or empty")
    private String branchAddress;

}
