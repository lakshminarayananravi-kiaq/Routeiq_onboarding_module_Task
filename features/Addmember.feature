Feature: RouteIQ - Users & roles

Background:
# step 1 -organization & braches valid form
Given user is logged in and on the Operations dashboard
When user clicks on Onboarding from the sidebar menu
Then onboarding page should be displayed
When user fills organization details

 | Organization name       | RouteIQ Demo Organization                              |
 | Primary branch name     | Bhiwandi central hub                                   |
 | Hub Code                | BH-001                                                 |
 |Depot Address            | Rajiv Gandhi Salai , Elcot Sez, sholiganallur, Chennai |
 | City                    | Chennai                                                |
 | State                   | Tamil Nadu                                             |
 | Postal Code             | 600119                                                 |
 | Operating timezone      | Asia/Kolkata                                           |
 | Operating hours         | 09:00 - 20:00                                          |
 
 And user clicks on Continue button
 Then setup progress should show "2 / 4"
 
# step 2 - Fleet & vehicles valid form

When user clicks on Add vehicle button
Then Add Starter Vehicle form should be displayed
And user fills vehicle details
| Registration Plate      | FAKER_REGNO |
| Fuel type               | CNG         |
| Model                   | Tata Ace    |
| Payload Capacity        | 2.5         |
| Body Type               | Open Body   |
| Telematics Feed         | CELLULAR    |

And user clicks on Save Vehicle button
And new vehicle registration number should be displayed in the first row of the list
When user clicks on Continue button in fleet step
Then setup progress should show "3 / 4"
And "Add your team" heading should be shown


# step 3 - Users & roles
@positive @addmember
Scenario: Add a new team member with valid details
When user clicks on Add another team member or driver
Then Add Team Member form should be displayed
When user fills team member details
| Full Name        | FAKER_NAME   |
| Work Email       | FAKER_EMAIL  |
| Mobile Number    | 9899786740   |
| Operational Role | Driver (Mobile ePOD & in-cab navigation)       |

And user clicks on Save & Add Member button
Then Add Team Member form should be closed
And new team member name should be displayed in the first row of the list


@negative @fullname
Scenario Outline: Invalid full name shows error
When user clicks on Add another team member or driver
Then Add Team Member form should be displayed
When user fills team member details
| Full Name  | <value>      |
|Work Email     | FAKER_EMAIL |
| Mobile Number | 9499209876 |
|Operational Role | Driver (Mobile ePOD & in-cab navigation) |

And user clicks on Save & Add Member button
Then member form should show error "<error>"
And Add Team Member form should be displayed

Examples:
|value      |    error               |
|           | Full name is required. |
| @@@$$     | Enter a valid Full name |
| 7327887223 | Enter a valid Full name |
| A          | Enter a valid Full name |
| ryiwryi@@782 | Enter a valid Full name |

@negative @workemail
Scenario Outline: Invalid work email shows error
When user clicks on Add another team member or driver
Then Add Team Member form should be displayed
When user fills team member details
| Full Name     | FAKER_NAME     |
|Work Email     | <value>    |
| Mobile Number | 8593945898   |
|Operational Role | Driver (Mobile ePOD & in-cab navigation) |

And user clicks on Save & Add Member button
Then member form should show error "<error>"
And Add Team Member form should be displayed

Examples:
|value      |    error               |
|           | Enter a valid email address. |
| @@@$$     | Enter a valid email address. |
| 7327887223 | Enter a valid email address. |
| A          | Enter a valid email address.  |
| ryiwryi@@782 | Enter a valid email address. |



@negative @mobile
Scenario Outline: Invalid mobile number shows error
When user clicks on Add another team member or driver
Then Add Team Member form should be displayed
When user fills team member details
| Full Name     | FAKER_NAME     |
|Work Email     | FAKER_EMAIL    |
| Mobile Number | <value>   |
|Operational Role | Driver (Mobile ePOD & in-cab navigation) |

And user clicks on Save & Add Member button
Then member form should show error "<error>"
And Add Team Member form should be displayed

Examples:
|value      |    error               |
|           | Enter a valid 10-digit Indian mobile number. |
| 73278     | Enter a valid 10-digit Indian mobile number. |
| 1111111113 | Only India (+91) numbers are supported currently. |







 
 