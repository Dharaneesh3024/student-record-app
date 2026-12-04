# Merge Conflict Notes

## How the conflict was created

Two branches were created from the same commit on `main`. Both changed the
same line in `StudentService.java`, the `PASS_MARK` constant.

| Branch | Change |
|--------|--------|
| `pass-mark-40` | `PASS_MARK = 50` changed to `PASS_MARK = 40` |
| `pass-mark-45` | `PASS_MARK = 50` changed to `PASS_MARK = 45` |

`pass-mark-40` was merged into `main` first and went through cleanly.
Merging `pass-mark-45` afterwards stopped with:

```
CONFLICT (content): Merge conflict in src/main/java/studentrecord/StudentService.java
Automatic merge failed; fix conflicts and then commit the result.
```

## How it was resolved

1. Ran `git status` to find the file marked as both modified.
2. Opened `StudentService.java` and looked at the section between `<<<<<<<` and `>>>>>>>`.
3. Kept the value 45 and deleted the three marker lines and the value 40.
4. Ran `git add src/main/java/studentrecord/StudentService.java` to mark it as resolved.
5. Ran `git commit` to complete the merge.


