### Quality Policy
> Describe your Quality Policy in detail for this Sprint (remember what I ask you to do when I talk about the "In your Project" part in the lectures and what is mentioned after each assignment (in due course you will need to fill out all of them, check which ones are needed for each Deliverable). You should keep adding things to this file and adjusting your policy as you go.
> Check in Project: Module Concepts document on Canvas in the Project module for more details 

**GitHub Workflow** (start Sprint 1)
> - When a User Story is added to a Sprint, that User Story should have a corresponding branch created in the remote GitHub repository using the naming convention "US#(number)-(DescriptiveTitle)" if a User Story for that branch does not already exist.
> - User Story branches should branch from Dev.
> - Each member of the team will work from a local copy of the remote User Story branch corresponding to the tasks they are assigned.
> - Every pull request to Dev needs to be reviewed by a team member who is not the person who wrote the request.
> - Every pull request must be merged by the git master.
> - Git Master will communicate any pull requests conflicts as soon as possible.
> - Team members will ensure that changes to Dev are merged to their working branches as soon as possible. 
> - When a user story is complete, a pull request for that user story to be merged with dev should be created.
> - Pull requests made to Dev from incomplete User Stories should be carefully considered.

**Unit Tests Blackbox** (start Sprint 2)
> - All merges to Dev must be tested before creating a pull request.
> - All code should be tested with a combination of black box testing, white box testing, and static analysis.
> - Test cases should be made for each equivalence partition and boundary value.
> - Test cases should be written by the team member who wrote the code or any volunteer.
> - Test cases should be executed by the team member who wrote the code and their results should be validated by a reviewer.
> - Changes that are incomplete, or cannot reasonably be blackbox or whitebox tested should still undergo static analysis and smoke testing.

 **Unit Tests Whitebox** (online: start Sprint 2, campus: start Sprint 3)
> - Whitebox test cases should be focused on complete node and edge coverage.
> - Most Blackbox test guidelines apply, including testing all code, who writes and executes the tests, and ensuring that code is tested before being merged to Dev.

**Code Review** (online: start Sprint 2, campus: start Sprint 2)
  > Describe your Code Review policy for on campus it is ok to have a less formal process in Sprint 2, should be updated in Sprint 3 though
> - All merges to Dev must be reviewed by at least two reviewers, not counting the dev who created the pull request.
> - Code reviews should be completed in a timely fashion. 
> - Code review requests should be sent to every member of the group through github when a pull request is made.
> - Code should be merged after no less than two approval reviews, however, a single disapproving review must be resolved before merging, regardless of the number of approvals.
> - 

  > Include a checklist/questions list which every developer will need to fill out/answe when creating a Pull Request to the Dev branch.

### Code Review Developer Checklist

- [ ] Code Compiles
- [ ] Code has been self-tested and includes unit tests
- [ ] Code is properly documented/commented
- [ ] Code is professionally formatted
- [ ] There are no sections of commented-out code.
- [ ] Relevant exceptions are considered and handled
- [ ] Code follows coding standards
- [ ] Codebase is up-to-date with Dev (Pull Request is a fast-forward)

  > Include a checklist/question list which every reviewer will need to fill out/anser when conducting a review, this checklist (and the answers of course) need to be put into the Pull Request review.

### Code Review Reviewer Checklist

- [ ] Comments are useful and not filler
- [ ] Comments do not distract from readability
- [ ] Types, methods, and parameters match what is expected by other classes
- [ ] Unit tests are present and correct
- [ ] Common errors have been checked
- [ ] Exceptions are used appropriately

**Static Analysis**  (online: start Sprint 3, campus: start Sprint 3)
  > Your Static Analysis policy   

**Continuous Integration**  (start Sprint 3, campus: start Sprint 3)
  > Your Continuous Integration policy
