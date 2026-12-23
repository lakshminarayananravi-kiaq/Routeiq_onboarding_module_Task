Feature: RouteIQ Onboarding navigation As an organziation admin I want to open the Onboarding page from the sidebar 

Background:
Given user is logged in and on the Operations dashboard

 @onboarding 
 Scenario: User opens Onboarding page from sidebar menu
 When user clicks on Onboarding from the sidebar menu
 Then onboarding page should be displayed
 And "Set up your organization" heading should be shown
 And setup progress should show "1 / 4"
 
 
 @orgsetup
 Scenario: Fill Organization details and continue to Fleet & vehicles step
 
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
 And "Configure your fleet & vehicles" heading should be shown
 
 
 @orgname
 Scenario Outline: Organization name with invalid values
 
 When user clicks on Onboarding from the sidebar menu
 Then onboarding page should be displayed
 When user fills organization details
 | Organization name    | <value>                                                |
 | Primary branch name  | Bhiwandi central hub                                   |
 | Hub Code             | BH-001                                                 |
 | Depot Address        | Rajiv Gandhi Salai , Elcot Sez, sholiganallur, Chennai |
 | City                 | Chennai                                                |
 | State                | Tamil Nadu                                             |
 | Postal Code          | 600119                                                 |
 | Operating timezone   | Asia/Kolkata                                           |
 | Operating hours      | 09:00 - 20:00                                          |

And user clicks on Continue button
Then "<error>" validation message should be shown
And setup progress should show "1 / 4"
 
 Examples: 
| value                           | error                                              |
|                                 | Organization name is required                      |
| @@%$%@                          | Organization name must contain at least one letter |
| 87686899879798                  | Organization name must contain at least one letter |
| qereytruyt657879656@@           | Enter a valid Organization name                    |
| Route,Tiger,Apex,2242,fvefe1313 | Enter a valid Organization name                    |    
| tqwutqwiueyiuqruiqtruiqiurtquiruqiruiqriquyriqyriqriqiryqir | Enter a valid Organization name |


@branchname
 Scenario Outline: Primary branch name with invalid values
 
 When user clicks on Onboarding from the sidebar menu
 Then onboarding page should be displayed
 When user fills organization details
 | Organization name    | RouteIQ Demo Organization                                            |
 | Primary branch name  | <value>                                 |
 | Hub Code             | BH-001                                                 |
 | Depot Address        | Rajiv Gandhi Salai , Elcot Sez, sholiganallur, Chennai |
 | City                 | Chennai                                                |
 | State                | Tamil Nadu                                             |
 | Postal Code          | 600119                                                 |
 | Operating timezone   | Asia/Kolkata                                           |
 | Operating hours      | 09:00 - 20:00                                          |

And user clicks on Continue button
Then "<error>" validation message should be shown
And setup progress should show "1 / 4"

 Examples: 
| value                                                       | error                                        |
|                                                             | Primary branch name is required              |
| @@%$%@                                                      | Branch name must contain at least one letter |
| 87686899879798                                              | Branch name must contain at least one letter |
| @#$%&*                                                      | Enter a valid Branch name                    |
| Bhiwandi,Chennai,Pallavaram                                 | Enter a valid Branch name                    |    
| tqwutqwiueyiuqruiqtruiqiurtquiruqiruiqriquyriqyriqriqiryqir | Enter a valid Branch name                    |
| yrwwebufbw263@@@                                            | Enter a valid Branch name                    |


@hubCode
 Scenario Outline: Hub Code with invalid values
 
 When user clicks on Onboarding from the sidebar menu
 Then onboarding page should be displayed
 When user fills organization details
 | Organization name    | RouteIQ Demo Organization                              |
 | Primary branch name  | Bhiwandi central hub                                   |
 | Hub Code             | <value>                                                |
 | Depot Address        | Rajiv Gandhi Salai , Elcot Sez, sholiganallur, Chennai |
 | City                 | Chennai                                                |
 | State                | Tamil Nadu                                             |
 | Postal Code          | 600119                                                 |
 | Operating timezone   | Asia/Kolkata                                           |
 | Operating hours      | 09:00 - 20:00                                          |

And user clicks on Continue button
Then "<error>" validation message should be shown
And setup progress should show "1 / 4"

 Examples: 
| value                                                       | error                                                     |
|                                                             | Hub Code is required                                      |
| @@%$%@                                                      | Hub Code must contain at least one letter (e.g. KUND-001) |
| BH 001                                                      | Enter a valid Hub Code                                    |
| 648928146987194194                                          | Hub Code must contain at least one letter (e.g. KUND-001) |
| Bhiwandi,Chennai,Pallavaram                                 | Enter a valid Hub Code                                    |    
| BH-001,CH-002,JH-009                                        | Enter a valid Hub Code                                    |


@depotAddress
 Scenario Outline: Depot Address with invalid values
 
 When user clicks on Onboarding from the sidebar menu
 Then onboarding page should be displayed
 When user fills organization details
 | Organization name    | RouteIQ Demo Organization                              |
 | Primary branch name  | Bhiwandi central hub                                   |
 | Hub Code             | BH-001                                                 |
 | Depot Address        | <value>                                                |
 | City                 | Chennai                                                |
 | State                | Tamil Nadu                                             |
 | Postal Code          | 600119                                                 |
 | Operating timezone   | Asia/Kolkata                                           |
 | Operating hours      | 09:00 - 20:00                                          |

And user clicks on Continue button
Then "<error>" validation message should be shown
And setup progress should show "1 / 4"

 Examples: 
| value                                                       | error                                                             |
|                                                             | Address line 1 is required                                        |
| yyeyeqeyw unknown street                                    | Enter a valid Depot Address                                       |
| uwriwi@%@5666727                                            | Enter a valid Depot Address                                       |
| 648928146987194194                                          | Depot address must contain at least one letter (not numbers only) |   
| qwertyuiopqwertyuiopqwertyuiopwertyuiopqwertyuiopwertyuio   | Enter a valid Depot Address                                       |


@city
 Scenario Outline: City with invalid values
 
 When user clicks on Onboarding from the sidebar menu
 Then onboarding page should be displayed
 When user fills organization details
 | Organization name    | RouteIQ Demo Organization                              |
 | Primary branch name  | Bhiwandi central hub                                   |
 | Hub Code             | BH-001                                                 |
 | Depot Address        | Rajiv Gandhi Salai , Elcot Sez, sholiganallur, Chennai |
 | City                 | <value>                                               |
 | State                | Tamil Nadu                                             |
 | Postal Code          | 600119                                                 |
 | Operating timezone   | Asia/Kolkata                                           |
 | Operating hours      | 09:00 - 20:00                                          |

And user clicks on Continue button
Then "<error>" validation message should be shown
And setup progress should show "1 / 4"

 Examples: 
| value                                                       | error                                                             |
|                                                             | City is required                                                  |
| $@@@$                                                       | Enter a valid city name (letters only)                            |
| 36861931891871838                                           | Enter a valid city name (letters only)                            |
| C                                                           | Enter a valid city name                                           |   
| qwertyuiopqwertyuiopqwertyuiopwertyuiopqwertyuiopwertyuio   | Enter a valid city name                                           |
| Chennai,Mumbai,Bangalore                                    | Enter a valid city name (letters only)                            |
| Chennai@@717881                                             |  Enter a valid city name (letters only)                           |


@state
 Scenario Outline: State with invalid values
 
 When user clicks on Onboarding from the sidebar menu
 Then onboarding page should be displayed
 When user fills organization details
 | Organization name    | RouteIQ Demo Organization                              |
 | Primary branch name  | Bhiwandi central hub                                   |
 | Hub Code             | BH-001                                                 |
 | Depot Address        | Rajiv Gandhi Salai , Elcot Sez, sholiganallur, Chennai |
 | City                 | Chennai                                                |
 | State                | <value>                                                |
 | Postal Code          | 600119                                                 |
 | Operating timezone   | Asia/Kolkata                                           |
 | Operating hours      | 09:00 - 20:00                                          |

And user clicks on Continue button
Then "<error>" validation message should be shown
And setup progress should show "1 / 4"

 Examples: 
| value                                                         | error                                                              |
|                                                               | State is required                                                  |
| $@@@$                                                         | Enter a valid state name (letters only)                            |
| 36861931891871838                                             | Enter a valid state name (letters only)                            |
| C                                                             | Enter a valid state name                                           |   
| qwertyuiopqwertyuiopqwertyuiopwertyuiopqwertyuiopwertyuio     | Enter a valid state name                                           |
| TamilNadu,Mumbai,Bangalore                                    | Enter a valid state name (letters only)                            |
| TamilNadu@@717881                                             | Enter a valid state name (letters only)                            |

@postalCode
 Scenario Outline: postal code with invalid values
 
 When user clicks on Onboarding from the sidebar menu
 Then onboarding page should be displayed
 When user fills organization details
 | Organization name    | RouteIQ Demo Organization                              |
 | Primary branch name  | Bhiwandi central hub                                   |
 | Hub Code             | BH-001                                                 |
 | Depot Address        | Rajiv Gandhi Salai , Elcot Sez, sholiganallur, Chennai |
 | City                 | Chennai                                                |
 | State                | Tamil Nadu                                             |
 | Postal Code          | <value>                                                |
 | Operating timezone   | Asia/Kolkata                                           |
 | Operating hours      | 09:00 - 20:00                                          |

And user clicks on Continue button
Then "<error>" validation message should be shown
And setup progress should show "1 / 4"

 Examples: 
| value                                                         | error                                                              |
|                                                               | Postal Code is required                                            |
| $@@@$                                                         | Enter a valid postal code (e.g. 600069)                            |
| 36861931891871838                                             | Enter a valid postal code (e.g. 600069)                            |
| C                                                             | Enter a valid postal code (e.g. 600069)                            |   
| Cweuiqwu@@                                                    | Enter a valid postal code (e.g. 600069)                            |
| iweioe                                                        | Enter a valid postal code                                          |
| TamilNadu@@717881                                             | Enter a valid postal code (e.g. 600069)                            |


@operatinghours
 Scenario Outline: Operating hours with invalid values
 
 When user clicks on Onboarding from the sidebar menu
 Then onboarding page should be displayed
 When user fills organization details
 | Organization name    | RouteIQ Demo Organization                              |
 | Primary branch name  | Bhiwandi central hub                                   |
 | Hub Code             | BH-001                                                 |
 | Depot Address        | Rajiv Gandhi Salai , Elcot Sez, sholiganallur, Chennai |
 | City                 | Chennai                                                |
 | State                | Tamil Nadu                                             |
 | Postal Code          | 600069                                                 |
 | Operating timezone   | Asia/Kolkata                                           |
 | Operating hours      | <value>                                         |

And user clicks on Continue button
Then "<error>" validation message should be shown
And setup progress should show "1 / 4"

 Examples: 
| value                                                         | error                                                              |
|                                                               | Operating hours are required                                       |
| abc                                                           | Enter a valid Operating hours                                      |
| 36861931891871838                                             | Enter a valid Operating hours                                      |
| C                                                             | Enter a valid Operating hours                                      |   
| 25:00 - 26:00                                                 | Enter a valid Operating hours                                      |
| 09:00 - 09:00                                                 | Enter a valid Operating hours                                      |
| euyweq - 20:00                                                | Enter a valid Operating hours                                      |


