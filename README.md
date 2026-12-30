# TreeBark+ (UNOFFICIAL)

Build with Gradle 8.14.3 and JDK 21 using `gradle build` (Java 17 target). Find the JAR in build/libs.

Dedicated server tests passed for stripping and restoring 21 blocks, wrong bark and Creative use. Graphical client untested.

Stripped a beam by mistake? Use the matching bark on the stripped block to restore its original surface without rotating the beam. Axes drop bark when stripping logs, wood, Nether stems, hyphae and bamboo blocks. Spare bark also works as furnace fuel.

Install on both client and server with Fabric Loader 0.16.14 or newer and Fabric API for Minecraft 1.20.1. Liby is not required.

This unofficial backport of TreeBark+ 4.3 by Nico_44 replaces Liby registration with Fabric API and corrects bamboo restoration and the bark tag. Licensed under GPLv3.

Original project: https://modrinth.com/mod/treebark

Backport source: https://github.com/JustHari01/TreeBark-1.20.1-Fabric-Backport

AI tools assisted with porting, testing, icon preparation and documentation.
