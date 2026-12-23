@fleet
Feature: RouteIQ Onboarding - Fleet & vehhicles

Background:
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
 
@positive @addvehicle
Scenario: Add a new vehicle in the list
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

@negative @regplate
Scenario Outline: Invalid registration plate show error
When user clicks on Add vehicle button
Then Add Starter Vehicle form should be displayed
When user fills vehicle details
| Registration Plate      | <value>     |
| Fuel type               | Diesel      |
| Model                   | Tata Sumo    |
| Payload Capacity        | 2.9        |
| Body Type               | Refrigerated  |
| Telematics Feed         | CELLULAR    |

And user clicks on Save Vehicle button
Then vehicle form should show error "<error>"
And Add Starter Vehicle form should be displayed

Examples:
|value     | error   |
|          | Please fill out this field.       |
|TN-09-MK  | Enter a valid Registration Plate |
|TN-77     | Enter a valid Registration Plate |
|HK-00-0000 | Enter a valid Registration Plate |
|KN         | length must be at least 4 characters long |


@negative @model
Scenario Outline: Invalid model show error
When user clicks on Add vehicle button
Then Add Starter Vehicle form should be displayed
When user fills vehicle details
| Registration Plate      | FAKER_REGNO     |
| Fuel type               | Diesel      |
| Model                   | <value>    |
| Payload Capacity        | 3.6       |
| Body Type               | Refrigerated  |
| Telematics Feed         | CELLULAR    |

And user clicks on Save Vehicle button
Then vehicle form should show error "<error>"
And Add Starter Vehicle form should be displayed

Examples:
|value              | error                             |
|                   | Please fill out this field.       |
| @&@               | Enter a valid Model               |
| 11232221221       | Enter a valid Model               |
|qywreqte553562@@@  | Enter a valid Model               |
| A                 | Enter a valid Model               |


@negative @payload
Scenario Outline: Invalid payload capacity show error
When user clicks on Add vehicle button
Then Add Starter Vehicle form should be displayed
When user fills vehicle details
| Registration Plate      | FAKER_REGNO     |
| Fuel type               | Diesel      |
| Model                   | TATA Maximo    |
| Payload Capacity        | <value>       |
| Body Type               | Dry Van        |
| Telematics Feed         | CELLULAR    |

And user clicks on Save Vehicle button
Then vehicle form should show error "<error>"
And Add Starter Vehicle form should be displayed

Examples:
|value              | error                                       |
|                   | Please fill out this field.                 |
| 0                 | Enter a valid payload capacity greater than 0.|         
| -1                | Enter a valid payload capacity greater than 0.       |
|q                  | Please enter a number.                   |