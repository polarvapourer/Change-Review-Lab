# Change Review Lab

A small Java experiment that compares two ways to identify who made a code edit and checks whether the edit changed the program's behaviour.

The program simulates four edits to a rule that allows each team to submit at most two designs. Two scenarios reformat the code. The other two change `<= 2` to `< 2`, which rejects teams that submit exactly two designs.

## Run locally

With JDK 25, open PowerShell in the repository folder and run:

```powershell
java .\src\ChangeReviewLab.java
```

In IntelliJ IDEA, open `src/ChangeReviewLab.java` and click the green arrow beside `main`.

## Release

Download [Change Review Lab 1.0.0](https://github.com/polarvapourer/Change-Review-Lab/releases/tag/v1.0.0). With Java 25 or later, run the downloaded JAR:

```powershell
java -jar .\ChangeReviewLab-1.0.0.jar
```

## Results

| How the program identifies the edit's source | Correct | Wrong | Unknown |
|---|---:|---:|---:|
| Guesses from where the edit happened | 1 | 3 | 0 |
| Uses the recorded source when available | 2 | 0 | 2 |

The formatter cases matched the original rule on all four inputs tested. The stricter rule changed the result for exactly two submissions from `true` to `false`. The experiment uses simulated edit records and assumes the recorded source is accurate when available.

## Research inspiration

Etemadi, V. and Robles, G. (2026). [SmartLens: Turning AI Agent Changes into Learning, Review, and Risk Signals in the IDE](https://arxiv.org/abs/2611.34377). arXiv preprint.