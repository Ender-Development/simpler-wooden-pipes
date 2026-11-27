# Changelog

<!--
Writing a changelog is a good practice for maintaining a clear history of changes in your project.
Try to follow the [Common Changelog](https://common-changelog.org/) conventions.
-->

## [Unreleased]

### Additions

### Changes

### Bugfixes

### Miscellaneous

## [1.9.2] - 2026-11-27

### Bugfixes

- replace logo with the simpler one
- typo in mod description

### Miscellaneous

- manually patch buildscript
- update buildscripts 2.4.4 -> 2.4.5

## [1.9.1] - 2026-11-27

### Miscellaneous

- update buildscripts 2.4.3 -> 2.4.4

## [1.9.0] - 2026-11-27

### Additions

- option to disable pump world interaction
- option to disable water generation via pump
- option to disable pipe extraction
- break pipes and pumps when pushed with piston
- disable pipes and pumps via redstone

### Changes

- reduce redstone particles

### Bugfixes

- revert pump to pipe check

### Miscellaneous

- remove catalyx from repo
- update buildscripts 2.4.2 -> 2.4.3
- update CHANGELOG.md format
- setup auto publishing
- formatting
- formatting and header
- adapt ender-development.org buildscripts

## [1.8.0]

- rewrote the pipe logic, no more random fluid transfer
- improved pump logic

## [1.7.0]

- fix server crash
- improved pipe model renderer

## [1.6.0]

- fix crash with `toolprogression` mod
- fix weird creative inventory behavior

## [1.5.0]

- allow changing the default pipe material
- fixed a edge case where the default pipe wouldn't have any nbt data and would connect to all other pipes
- fixed a edge case where the default pipe wouldn't be able to transport fluids at all
- break particles will now use the pipe's material texture
- mining particles will now use the pipe's material texture
- running particles will now use the pipe's material texture
- landing particles will now use the pipe's material texture
- overhauled extraction item config handler

## [1.4.0]

- hide default pipes from JEI, when recipes are disabled
- improve sound handling when breaking pipes
- improve pipe naming depending on the block used as material
- improve tooltip coloring

## [1.3.0]

- Initial fork
- improved melting mechanic
- improved config

[Unreleased]: https://github.com/Ender-Development/simpler-wooden-pipes/compare/1.9.2...HEAD
[1.9.2]: https://github.com/Ender-Development/simpler-wooden-pipes/compare/1.9.1...1.9.2
[1.9.1]: https://github.com/Ender-Development/simpler-wooden-pipes/compare/1.9.0...1.9.1
[1.9.0]: https://github.com/Ender-Development/simpler-wooden-pipes/compare/1.8.0...1.9.0
[1.8.0]: https://github.com/Ender-Development/simpler-wooden-pipes/compare/1.7.0...1.8.0
[1.7.0]: https://github.com/Ender-Development/simpler-wooden-pipes/compare/1.6.0...1.7.0
[1.6.0]: https://github.com/Ender-Development/simpler-wooden-pipes/compare/1.5.0...1.6.0
[1.5.0]: https://github.com/Ender-Development/simpler-wooden-pipes/compare/1.4.0...1.5.0
[1.4.0]: https://github.com/Ender-Development/simpler-wooden-pipes/compare/1.3.0...1.4.0
[1.3.0]: https://github.com/Ender-Development/simpler-wooden-pipes/commits/1.3.0
