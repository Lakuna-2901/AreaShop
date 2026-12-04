# Changelog (lakuna port)

## 2.6.0-lakuna.1 (Paper 1.21.1 port)

Unofficial port of AreaShop 2.6.0 (upstream: NLthijs48/AreaShop, GPL-3.0)
to Paper 1.21.1 / Java 21.

### Module pruning
The upstream multi-module build carried a handler module for every historic
WorldEdit/WorldGuard/Bukkit generation. Only the newest line is kept, which
is also what the runtime version detection selects for current servers:
- kept: `areashop-interface`, `areashop-bukkit-1_13`,
  `areashop-worldguard-7_beta_2`, `areashop-worldedit-7_beta_4`, `AreaShop`
- removed: bukkit-1_12, worldguard-5/6/6_1_3/7_beta_1,
  worldedit-5/6/7_beta_1, fastasyncworldedit
  (WorldGuard 7.0.9 reports a 7.x version and WorldEdit 7.3.9 falls through
  to the newest handler in the upstream detection logic, so the kept
  handlers are the ones selected at runtime.)

### Build / dependencies
- All `system`-scope dependencies pointing at bundled 2013-2019 jars in
  `dependencies/` were replaced by real artifacts:
  paper-api 1.21.1 (was craftbukkit/bukkit 1.7.9-1.13),
  worldedit-bukkit 7.3.9, worldguard-bukkit 7.0.9 (EngineHub repo),
  VaultAPI 1.7.1 via JitPack.
- The author's libraries are taken from JitPack:
  `com.github.NLthijs48:InteractiveMessenger:master-SNAPSHOT` and
  `com.github.NLthijs48:BukkitDo:819d51ec2b` (the author's own Maven repo,
  maven.wiefferink.me, no longer exists).
- Dead http repositories (hc.to, wiefferink.me, bstats.org) replaced by
  PaperMC / EngineHub / JitPack.
- The checkstyle execution bound to the `validate` phase was removed from
  the parent pom (style enforcement is not part of this port).
- maven-shade-plugin 2.4.3 -> 3.5.3, maven-compiler-plugin 3.5.1 -> 3.11.0,
  Java 8 -> 21. plugin.yml `api-version` 1.13 -> '1.21'; the `${build.number}`
  suffix (historically a Jenkins build number) now expands to empty.

### Code changes
- commons-lang 2.x (`org.apache.commons.lang`) is gone from modern servers;
  the six usages (StringUtils, ExceptionUtils) were migrated to
  commons-lang3, which Paper ships. The WorldEdit handler additionally got a
  tiny local stack-trace helper instead of the lang2 ExceptionUtils.
- bStats metrics removed: `Analytics.start()` is now a no-op (the upstream
  build used bStats 1.1 from a repository that no longer exists; same
  treatment as other revived plugins in this series).

### Verification
- Full reactor builds clean on Paper 1.21.1 / Java 21.
- Verified on a Paper 1.21.1 test server with WorldEdit 7.3.9,
  WorldGuard 7.0.12, Vault 1.7.3 and EssentialsX 2.22.0 (economy)
  temporarily installed: clean enable; a test bot created a WorldGuard
  region, registered it with `/as add rent`, received money and rented it
  (`/as rent`), and `/as info region` showed the rented state with correct
  pricing/payback figures.
