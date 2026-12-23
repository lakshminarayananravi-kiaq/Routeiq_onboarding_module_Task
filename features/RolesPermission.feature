
Feature: RouteIQ Onboarding - Roles & permission 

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

#step 3- User & roles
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

@positive @rolematrix
Scenario: verify the Roles & Permission page after adding a team member
When user clicks on Continue to roles button
Then setup progress should show "4 / 4"
And Roles & Permission page should be displayed
And "RBAC Security Specification & Role Matrix" heading should be shown
And Export Matrix CSV button should be clickable
And role matrix should displayed the column headings
| Permission Capability |
| ORG_ADMIN      |
| FLEET_MANAGER      |
| DISPATCHER         |
| DRIVER             |



