# Test Results

All tests were run manually through the console menu. Starting data unless stated otherwise:
Student Sara (ID 101, grade 9), Teacher Omar (ID 102, Science), Book 201, Magazine 202, DVD 203.

| # | Test case | What I did | Expected | Actual result |
|---|-----------|-----------|----------|---------------|
| 1 | Successful borrow and return with correct fee | Sara (101) borrowed Book 201, then returned it 6 days late | Borrow succeeds; book shows borrower 101; Sara 1/3. After return: fee `EGP 3.00`, book available, Sara 0/3 | Matched. Display showed `Borrowed by: 101` and `Held: 1/3`, then `Item returned successfully. Late fee: EGP 3.00`, `Held: 0/3`. Pass |
| 2 | On-time return | Sara borrowed Magazine 202, returned it with 0 days late | Fee `EGP 0.00`; magazine available; Sara 0/3 | `EGP 0.00` shown; magazine `Available`; Sara `Held: 0/3`. Pass |
| 3 | Borrow an item someone already holds | Sara held Book 201; Omar (102) tried to borrow Book 201 | Rejected, nothing changes | `Cannot borrow: item is already borrowed`; book still `Borrowed by: 101`; Sara 1/3, Omar 0/5. Pass |
| 4 | Return with the wrong member ID | Sara held Book 201; Omar tried to return it | Rejected, nothing changes | `Cannot return: this member does not hold this item`; records unchanged. Pass |
| 5 | Student borrows a fourth item | Sara borrowed 201, 202, 203, then tried Book 204 | Fourth loan rejected; 204 stays available; Sara 3/3 | `Cannot borrow: member has reached the borrowing limit`; 204 `Available`; Sara `Held: 3/3`. Pass |
| 6 | Teacher borrows a sixth item | Omar borrowed 201, 202, 203, 204, 205, then tried Book 206 | Sixth loan rejected; 206 stays available; Omar 5/5 | `Cannot borrow: member has reached the borrowing limit`; 206 `Available`; Omar `Held: 5/5`. Pass |
| 7 | Magazine returned late | Omar returned Magazine 202, 4 days late | Fee `EGP 1.00` (4 x 0.25); magazine available; Omar 4/5 | `EGP 1.00`; magazine `Available`; Omar `Held: 4/5`. Pass |
| 8 | DVD returned late | Omar returned DVD 203, 10 days late | Fee `EGP 10.00` (10 x 1.00); DVD available; Omar 3/5 | `EGP 10.00`; DVD `Available`; Omar `Held: 3/5`. Pass |
| 9 | Letters where a number is expected | In Borrow, typed `abc` then `ayz` as member ID, then `102` and item `203` | Program asks again without crashing; loan works after valid input | `Invalid number, please try again` shown twice; after `102` and `203`: `Item borrowed successfully`. Pass |
| 10a | Duplicate ID | Tried to add Book with ID 201 (already exists) | Rejected, nothing stored | `Cannot add item: an item with this ID already exists`; list still has one item with ID 201. Pass |
| 10b | Full array | Filled the catalogue to 10 items (201-210), then tried to add Book 211 | Rejected, nothing stored | `Cannot add item: library is full`; list has exactly 10 items, no 211. Pass |
