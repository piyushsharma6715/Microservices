package com.demo.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(
        name = "CustomerDetails",
        description = "Schema to hold Customer, Account, Cards and Loans Details"
)
public class CustomerDetailsDto {

    @Schema(
            description = "Name of the customer", example = "Piyush Sharma"
    )
    @NotEmpty(message = "Name cannot be null or empty")
    @Size(min = 5, max = 30, message = "The length of the customer should be between 5 and 30")
    private String name;

    @Schema(
            description = "Email id of customer", example = "piyush@iris.com"
    )
    @NotEmpty(message = "Email cannot be null or empty")
    @Email(message = "Email address should be a valid value")
    private String email;

    @Schema(
            description = "Mobile Number of customer", example = "9838439393"
    )
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile number must be 10 digits")
    private String mobileNumber;

    @Schema(
            description = "Account details of customer"
    )
    private AccountsDto accountsDto;

    @Schema(
            description = "Card details of customer"
    )
    private CardsDto cardsDto;

    @Schema(
            description = "Loan details of customer"
    )
    private LoansDto loansDto;

}
