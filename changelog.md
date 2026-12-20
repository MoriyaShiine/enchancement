------------------------------------------------------
Version 26.4-r1
------------------------------------------------------
- update to 26.4
- rename Frostbite to Frigid
- Silk Touch is now disabled while sneaking
- fix fishing hooks not working on vehicles in some cases
- update Slide's description to account for new vanilla text wrapping

------------------------------------------------------
Version 26.3-r6
------------------------------------------------------
- add Arabic translation (merges https://github.com/MoriyaShiine/enchancement/pull/329)

------------------------------------------------------
Version 26.3-r5
------------------------------------------------------
- fix slide and bouncy infinite height bug (fixes https://github.com/MoriyaShiine/enchancement/issues/324)

------------------------------------------------------
Version 26.3-r4
------------------------------------------------------
- fix slamming not negating fall damage (fixes https://github.com/MoriyaShiine/enchancement/issues/323)

------------------------------------------------------
Version 26.3-r3
------------------------------------------------------
- update Turkish translation (merges https://github.com/MoriyaShiine/enchancement/pull/322)
- rename single level mode to levelless enchantments
- add enchanted book grinding config option
- fix anvils consuming all enchanted books when merging instead of only 1

------------------------------------------------------
Version 26.3-r2
------------------------------------------------------
- optimize enchantment access
- lazy shape context is no longer disabled when lithium is installed

------------------------------------------------------
Version 26.3-r1
------------------------------------------------------
- update to 26.3

------------------------------------------------------
Version 26.2-r7
------------------------------------------------------
- fix sprinting being 20% faster than in vanilla
  - adjust buoy speed to account for sprint fix
  - adjust e-speed speed to account for sprint fix
- gale now has slightly stronger jumps
- gale's glide is now faster
- increase maximum modifier for movement events

------------------------------------------------------
Version 26.2-r6
------------------------------------------------------
- use new fabric enchantment power api

------------------------------------------------------
Version 26.2-r5
------------------------------------------------------
- fix swapping between two of the same item resetting attack cooldown
- change log level of empty enchantment add/set attempt to debug instead of warn

------------------------------------------------------
Version 26.2-r4
------------------------------------------------------
- enchanting table chiseled bookshelf warning now wraps text

------------------------------------------------------
Version 26.2-r3
------------------------------------------------------
- merge https://github.com/MoriyaShiine/enchancement/pull/311
- merge https://github.com/MoriyaShiine/enchancement/pull/312
- fix https://github.com/MoriyaShiine/enchancement/issues/314
- fix https://github.com/MoriyaShiine/enchancement/issues/315
- fix https://github.com/MoriyaShiine/enchancement/issues/316
- fix infinite height interaction with slide and bouncy
- fix e-speed desync on horses in multiplayer
- make brimstone's hitbox more consistent
- update item tag translations

------------------------------------------------------
Version 26.1-r19
------------------------------------------------------
- merge https://github.com/MoriyaShiine/enchancement/pull/311
- merge https://github.com/MoriyaShiine/enchancement/pull/312
- fix https://github.com/MoriyaShiine/enchancement/issues/314
- fix https://github.com/MoriyaShiine/enchancement/issues/315
- fix https://github.com/MoriyaShiine/enchancement/issues/316
- fix infinite height interaction with slide and bouncy
- fix e-speed desync on horses in multiplayer
- make brimstone's hitbox more consistent
- update item tag translations

------------------------------------------------------
Version 26.2-r2
------------------------------------------------------
- fix frostbite not creating ice statues

------------------------------------------------------
Version 26.2-r1
------------------------------------------------------
- update to 26.2

------------------------------------------------------
Version 26.1-r17
------------------------------------------------------
- disableDurability config is now an enum that can be ALL, ENCHANTED, or NONE
  - ALL is the default, and means everything is unbreakable (existing functionality)
  - ENCHANTED means only enchanted items are unbreakable
  - NONE means nothing is unbreakable
- scatter is now more concentrated
- shields no longer lose charge when being held and instead lose it when blocking hits
- axes no longer directly break shields, but instead deal extra damage
- lumberjack is now more effective against shields
- axes now must be charged to damage shields
- move vanilla fixes to their own config option
- fix torch still firing while dead
- fix dupe bug with torch
- attribute swapping fix no longer cancels left click and instead properly resets attributes and attack cooldown immediately upon switching items

------------------------------------------------------
Version 26.1-r16
------------------------------------------------------
- merge https://github.com/MoriyaShiine/enchancement/pull/309
- fix brimstone needing and consuming arrows

------------------------------------------------------
Version 26.1-r15
------------------------------------------------------
- bouncy no longer bounces if you were hurt in the last second (fall damage is still negated)
- fire caused by enchantments now hits through fire resistance at a slower rate
- frostbite now has less of a slowdown
- torch now deals less damage but is fired much faster
- beheading now deals more damage with headshots
- fix https://github.com/MoriyaShiine/enchancement/issues/305
- fix https://github.com/MoriyaShiine/enchancement/issues/307
- fix a lot of things with frostbite
- fix scatter and torch not rendering or playing sounds properly on non-player mobs

------------------------------------------------------
Version 26.1-r14
------------------------------------------------------
- buoy is no longer canceled if the damage taken was drowning

------------------------------------------------------
Version 26.1-r13
------------------------------------------------------
- fix certain enchantments resetting with a delay when ping is high

------------------------------------------------------
Version 26.1-r12
------------------------------------------------------
- slide's slam now synergizes with bouncy, and both now work with modded fall damage sources (such a custom dripstone-like blocks)

------------------------------------------------------
Version 26.1-r11
------------------------------------------------------
- update Turkish translation (thanks Hexasan!)
  - merges https://github.com/MoriyaShiine/enchancement/pull/301
- reduce the maximum effective jump boost when using movement enchantments

------------------------------------------------------
Version 26.1-r10
------------------------------------------------------
- add e-speed boots enchantment
  - `Sprinting while grounded builds up an E-Meter, increasing your movement speed. Holding [Space] while at full power allows you float.`
- add burrowing pickaxe/shovel enchantment
  - `Mines blocks in a wide area while not sneaking. Increases damage dealt proportional to the attacked mob's armor.`
- merge scooping and bury
  - scooping now does slightly more damage
  - the effects of bury have been added to scooping
  - remove the bury enchantment
- nautilus armor can now be enchanted with chestplate enchantments
- nautilus now use buoy by propelling forward
- gale can now be used with buoy
- apex now does slightly more damage
- shields can now only be held up for 3 seconds before being disabled
- rework how movement multipliers function
- enchanting table list is now sorted alphabetically ignoring namespace
- rename rebalanceStatusEffects to rebalanceEffects
- update conventional enchantment tags
- base block tag cleanup
- fix horses using strafe when they shouldn't be

------------------------------------------------------
Version 26.1-r9
------------------------------------------------------
- update Turkish translation (thanks Hexasan!)
  - merges https://github.com/MoriyaShiine/enchancement/pull/299
- fix wind burst description
- fix some lang inconsistencies
- fix https://github.com/MoriyaShiine/enchancement/issues/298

------------------------------------------------------
Version 26.1-r8
------------------------------------------------------
- dash now takes current horizontal velocity into account
- bouncy now loses charge when taking damage
- merge molten and fire aspect
  - rename fire aspect to molten
  - swords and mining tools can have molten
  - items with molten both ignite entities and smelt mined blocks, and place fire when sneaking
- phasing now bypasses shields
- meteor now resets fall distance when used
- meteor now spawns lava particles even when used in the air
- wind burst is now slightly stronger on hit
- wind burst now creates a wind gust that pushes you and entities in front of you, instead of launching a wind charge
- beheading now deals 0.5 extra damage per level
- fix berserk rendering
- fix maces not resetting fall distance on client
- adjust trade rebalance books

------------------------------------------------------
Version 26.1-r7
------------------------------------------------------
- horse and wolf armor now get chestplate enchantments instead of boots enchantments, and saddles now get boots enchantments
- mountable mobs can now use air jump, direction burst, glide, and rotation burst components when mounted
- mobs with perception no longer need line of sight to find a target
- mobs with veil no longer render past a certain distance
- mobs with strafe now use it when attacking
- mobs with slide now use it to navigate
- mobs now properly use delay
- mobs with lunge now use it when attacking
- drowned now use riptide
- wardenspine now considers x rotation instead of y rotation if the attacked entity has body armor
- getting hit now cancels slamming
- reduce strength of slam storage jumps
- bouncy should no longer have a delay on servers
- charge jump progress no longer renders if you're riding a vehicle
- getting hit now briefly cancels buoy
- floating with buoy now reduces wet timer
- add wet timer hud indicator
- add key for buoy hovering out of water
- add dedicated sound events for buoy boosting
- increase sticky's honey trail size
- amethyst and ice shards now do more damage
- torch projectiles are now twice as fast and deal more damage
- riptide is now weaker
- elytra are now disabled for 3 seconds when attacked
- armor enchantments now work on body and saddle slots
- fix modded wolf armors not having durability
- fix push components resetting when losing durability
- fix certain enchantments not working in offhand or when a mob uses it
- fix riptide slowdown with amphibious (and depth strider)
- fix riptide having weird rotations when swimming
- fix spear attribute swapping
- fix players getting kicked for flying

------------------------------------------------------
Version 26.1-r6
------------------------------------------------------
**If you are playing on an existing world, please delete the enchancement configuration file and set the `minecraft:player_movement_check` gamerule to false**
- remove disableVelocityChecks config
  - the vanilla `minecraft:player_movement_check` gamerule now controls all "moved too quickly" and "moved wrongly" cases, and now defaults to false
- mace enchanted books are now more common in ominous vaults
- fix Turkish translation for overhaulEnchanting config option (thanks Hexasan!)
- add Brazilian Portuguese translation (Thanks RenanOSX)
  - merges https://github.com/MoriyaShiine/enchancement/pull/294

------------------------------------------------------
Version 26.1-r5
------------------------------------------------------
- update Turkish translation (thanks Hexasan!)
    - merges https://github.com/MoriyaShiine/enchancement/pull/292
- fix cooldowns not applying properly when changing back from dark form in nycto
- fix gale's glide cooldown not applying when swapping items
- add helper method for adding enchanted book icons
- increase adrenaline's speed bonus
- increase strafe's cooldown
- reduce the impact your movement has on strafe
- reduce buoy's horizontal movement when boosting out of water

------------------------------------------------------
Version 26.1-r4
------------------------------------------------------
- doubled adrenaline's damage reduction bonus
- strafe now chains your current movement if you're already moving in the direction you would be strafing
- strafe no longer needs you to be on the ground to recharge
- slide now reaches its max jump bonus much faster
- slide and slam particles are now visible in first person
- slide and sticky now have a slam storage synergy
- bouncy now passively charges when moving or bouncing, and keeps its charge when not sneaking
- buoy can now propel you outside of fluid as long as you're wet
- buoy now plays sounds when boosting
- entities with buoy can now receive and use dolphin's grace
- sticky is now slightly stronger, keeps your horizontal momentum, descends slightly slower, and respects forward and back keys being held
- fire caused by fire aspect and meteor no longer affects movement
- bows now play a ready sound when fully charged
- brimstone now travels much faster
- riptide now functions like in vanilla again
- thunderstruck now launches you forward when looking up instead of not at all
- mace enchantments no longer need you to be on the ground to activate
- using tridents and maces now slows you down less like with bows
- using bows, tridents, and maces no longer prevents sprinting
- lower ready sound volume of bows, tridents, and maces
  - they will get their own unique sounds in a future update
- grapple now has a unique sound (thanks EightSidedSquare!)
- fix being unable to edit config in mod menu until a world is loaded
- fix delayed projectiles not reducing in damage with consecutive hits when rebalanceProjectiles is false

------------------------------------------------------
Version 26.1-r3
------------------------------------------------------
- fix harnesses and nautilus armor being enchantable

------------------------------------------------------
Version 26.1-r2
------------------------------------------------------
- mangrove roots can now be cut down with lumberjack
- increase default maximum tree width from 7 to 11 blocks for lumberjack
- fix rare instances of passive efficiency not being activated

------------------------------------------------------
Version 26.1-r1
------------------------------------------------------
- update to 26.1
- trade rebalance is no longer enabled by default
- add spear enchanted books to strongholds
- adjust the chances of a few other enchanted book spawns
- horses no longer attempt to swim while riding them with buoy
- horses now propel themselves out of water if they have no passenger with buoy
- add netherite horse armor enchanting material
- add beheading drops for various mobs that were missing them
- fix visual inconsistencies with delay

------------------------------------------------------
Version 1.21.11-r8
------------------------------------------------------
- update Turkish translation, thanks Hexasan!
  - merges https://github.com/MoriyaShiine/enchancement/pull/287
- finish Enderscape compatbility, thanks notNoita!
  - merges https://github.com/MoriyaShiine/enchancement/pull/286
- fix game freeze if camera player is ever null

------------------------------------------------------
Version 1.21.11-r7
------------------------------------------------------
- fix https://github.com/MoriyaShiine/enchancement/issues/282

------------------------------------------------------
Version 1.21.11-r6
------------------------------------------------------
- add enderscape compat
- add universal ores compat
- both of the above are partially implemented by https://github.com/MoriyaShiine/enchancement/pull/278

------------------------------------------------------
Version 1.21.11-r5
------------------------------------------------------
- spears now have damage falloff (roughly as strong normally but weaker when used with very high velocities)
- adjust mace damage falloff (stronger than before)

------------------------------------------------------
Version 1.21.11-r4
------------------------------------------------------
- fix https://github.com/MoriyaShiine/enchancement/issues/276
- remove `enchancement:always_selectable` and `enchancement:unselectable` enchantment tags (redundant with `minecraft:in_enchanting_table`)

------------------------------------------------------
Version 1.21.11-r3
------------------------------------------------------
- fix https://github.com/MoriyaShiine/enchancement/issues/272
- fix visual inconsistencies with grapple

------------------------------------------------------
Version 1.21.11-r2
------------------------------------------------------
- fix https://github.com/MoriyaShiine/enchancement/issues/270

------------------------------------------------------
Version 1.21.11-r1
------------------------------------------------------
- update to 1.21.11

------------------------------------------------------
Version 1.21.10-r6
------------------------------------------------------
- fix inconsistent table behavior from previous version

------------------------------------------------------
Version 1.21.10-r5
------------------------------------------------------
- fix https://github.com/MoriyaShiine/enchancement/issues/265
- fix various changes not respecting config options
- fix enchanted books not being searchable in creative

------------------------------------------------------
Version 1.21.10-r4
------------------------------------------------------
- horses with buoy can now be dismounted when under fluid
- warp now works properly when traveling through dimensions
- riptide is no longer weaker
- brushes now have a cooldown when used on armadillos
- fix projectiles not bypassing iframes

------------------------------------------------------
Version 1.21.10-r3
------------------------------------------------------
- use new tooltip wrapping for specific cases instead of depending on tooltipfix
- fix frozen entities inconsistently applying their texture

------------------------------------------------------
Version 1.21.10-r2
------------------------------------------------------
- fix crash when rendering mannequins

------------------------------------------------------
Version 1.21.10-r1
------------------------------------------------------
- update to 1.21.10
  - copper tools and armor are weakly enchanted

------------------------------------------------------
Version 1.21.8-r5
------------------------------------------------------
- fix crash on first load

------------------------------------------------------
Version 1.21.8-r4
------------------------------------------------------
- merge https://github.com/MoriyaShiine/enchancement/pull/263
  - Upgrade Stored Enchantments Tooltip Component. Thanks EightSidedSquare!
- fix chiseled bookshelf peeking issues

------------------------------------------------------
Version 1.21.8-r3
------------------------------------------------------
- extracting, lumberjack, and torch no longer work outside the world border
- clean up leech code

------------------------------------------------------
Version 1.21.8-r2
------------------------------------------------------
- fix enchanting table dupe bug

------------------------------------------------------
Version 1.21.8-r1
------------------------------------------------------
- update to 1.21.8
- update to latest strawberrylib

------------------------------------------------------
Version 1.21.7-r11
------------------------------------------------------
- use proper checks for client player, camera entity, and spectator
- merge https://github.com/MoriyaShiine/enchancement/pull/259
  - adds Ukrainian translation. Thanks StarmanMine142!
- fix https://github.com/MoriyaShiine/enchancement/issues/260

------------------------------------------------------
Version 1.21.7-r10
------------------------------------------------------
- fix rare case where bedrock was obtainable from projectiles

------------------------------------------------------
Version 1.21.7-r9
------------------------------------------------------
- update to latest strawberrylib

------------------------------------------------------
Version 1.21.7-r8
------------------------------------------------------
- heavily optimize perception's entity xray code

------------------------------------------------------
Version 1.21.7-r7
------------------------------------------------------
- update to latest strawberrylib

------------------------------------------------------
Version 1.21.7-r6
------------------------------------------------------
- veil now removes your player locator bar waypoint
- clean up tags

------------------------------------------------------
Version 1.21.7-r5
------------------------------------------------------
- wandering traders can now be disarmed

------------------------------------------------------
Version 1.21.7-r4
------------------------------------------------------
- item stacks now remove the empty enchantment when loaded
- fix https://github.com/MoriyaShiine/enchancement/issues/253
- fix https://github.com/MoriyaShiine/enchancement/issues/254

------------------------------------------------------
Version 1.21.7-r3
------------------------------------------------------
- fix https://github.com/MoriyaShiine/enchancement/issues/252

------------------------------------------------------
Version 1.21.7-r2
------------------------------------------------------
- fix the charge jump bar being overridden by the player locator bar

------------------------------------------------------
Version 1.21.7-r1
------------------------------------------------------
- update to 1.21.7

------------------------------------------------------
Version 1.21.6-r1
------------------------------------------------------
- update to 1.21.6

------------------------------------------------------
Version 1.21.5-r12
------------------------------------------------------
- remove attribute swapping

------------------------------------------------------
Version 1.21.5-r11
------------------------------------------------------
- fix trident return slot crashing in offhand when disable durability is disabled

------------------------------------------------------
Version 1.21.5-r10
------------------------------------------------------
- fix https://github.com/MoriyaShiine/enchancement/issues/251

------------------------------------------------------
Version 1.21.5-r9
------------------------------------------------------
- fix warp tridents not returning to their correct slot
- fix rare case where warp would create client-only tridents
- fix https://github.com/MoriyaShiine/enchancement/issues/250
- merge https://github.com/MoriyaShiine/enchancement/pull/249

------------------------------------------------------
Version 1.21.5-r8
------------------------------------------------------
- tridents and maces now universally have a charge time of 1 second and can be interrupted
- tridents now play a ping sound when they're ready to launch
- tridents now return to the slot they were thrown from
- all mace enchantments now have a cooldown of 3 seconds that starts once you touch the ground
- enchanted books now stack to 16
- bundles now display the enchantments on enchanted books
- perception now gives mobs bigger attack/follow range
- strafe no longer gives antigravity when used on the ground
- buoy now prevents magma block damage
- buoy now has consistent speed over all, and descends slower
- leech now leeches for less time
- warp projectiles now return to their owner when they take damage
- entities are now unburied if they normally can't be but were before, such being buried and then going into spectator mode
- creakings can no longer be buried
- toggleable passive sound now only plays on client
- remove multiply charge time enchantment component
- fix gale doubling fall distance after jumping twice
- fix charge up animation for tridents and maces being stuttery
- fix enchanted tridents shot by drowned rendering as items after they die

------------------------------------------------------
Version 1.21.5-r7
------------------------------------------------------
- trial chamber rewards now only give enchanted chestplate books half as often
- fix air jumping not resetting fall distance

------------------------------------------------------
Version 1.21.5-r6
------------------------------------------------------
- every enchantment is now equally weighted and selectable when enchantment limit is enabled
- turtle master now gives 1 less level of resistance
- air mobility is no longer increased if you have slowness
- increase the maximum potency slowness can affect movement enchantments
- wind burst right click function now only starts decrementing cooldown when on ground
- fix veil decreasing detection range of non-hostile entities
- fix rare crash related to cached max levels
- merge https://github.com/MoriyaShiine/enchancement/pull/247

------------------------------------------------------
Version 1.21.5-r5
------------------------------------------------------
- fix enchanted chestplates not giving increased air mobility
- increased air mobility now resets when flying
- swords now innately have at least sweeping edge 1
- splash potions now set extended water time for less time
- slide water skipping now has momentum falloff
- buoy now gives less of a speed boost
- levitation can no longer be applied by chaos
- brimstone close range threshold has been increased

------------------------------------------------------
Version 1.21.5-r4
------------------------------------------------------
- fix enchanting table gui darkening the background more than it should be

------------------------------------------------------
Version 1.21.5-r3
------------------------------------------------------
- enchanting tables now require chiseled bookshelves nearby with enchanted books in them to access those enchantments in the table
- enchantments can now be transferred off of enchanted items and onto books using a grindstone
- chiseled bookshelves now show the item in the slot you're looking at
- enchanted books now show the items they can be applied to
- villagers no longer sell enchanted gear
- librarians now sell specific enchanted books related to the biome they're from
- enchanted books of a certain type are now guaranteed to spawn in certain structure chests. see the main mod page for info!
- enchanted books can no longer be applied to tools in an anvil
- various enchantment actions have been assigned game events
- randomly generated enchantment loot is now actually (seeded) random and no longer uses a hashing function to replace enchantments deterministically
- molten particles now disappear faster
- fix flying horses
- fix projectiles not bypassing cooldown

------------------------------------------------------
Version 1.21.5-r2
------------------------------------------------------
- leaves now drop leaf litter when broken with molten
- bogged now drop skeleton skulls with beheading
- readd iris support for brimstone rendering

------------------------------------------------------
Version 1.21.5-r1
------------------------------------------------------
- update to 1.21.5
- tridents thrown by players no longer despawn
- meteor and thunderstruck now generate in trial chambers
- fix creepers consuming flint and steel when interacted with
- fix internal datapack enchantments sometimes generating
- fix https://github.com/MoriyaShiine/enchancement/issues/239

------------------------------------------------------
Version 1.21.4-r8
------------------------------------------------------
- fix https://github.com/MoriyaShiine/enchancement/issues/237
- fix https://github.com/MoriyaShiine/enchancement/issues/238
- delay now works with all persistent projectiles and not just arrows

------------------------------------------------------
Version 1.21.4-r7
------------------------------------------------------
- merge https://github.com/MoriyaShiine/enchancement/pull/234
- fix https://github.com/MoriyaShiine/enchancement/issues/235

------------------------------------------------------
Version 1.21.4-r6
------------------------------------------------------
- merge https://github.com/MoriyaShiine/enchancement/pull/231
- add apex hoe enchantment
- - "Deals extra damage. Attacking from a distance always results in a critical hit."
- rebalance hoe stats to have less attack speed, more attack damage, and a bit of attack reach
- assimilation no longer automatically eats food while in combat
- armadillos now get scared from sliding players
- slightly adjust velocity for slide jumping and using meteor
- channeling now chains lightning on melee and ranged attack
- meteor and thunderstruck now charge faster
- buff thunderstruck range and damage
- fix thunderstruck sometimes damaging you anyway even if you hit an entity
- using fall damage negating enchantments now cancels thunderstruck
- fix wind burst always granting fall immunity
- remove impaled enchanting material overrides since the mod is dead
- enforce config match packet now runs every 5 seconds
- merge freeEnchantingBookMerging config into overhaulEnchantingTable config
- fix level inconsistencies with item renaming
- fix arrow dupe when piercing is enabled
- tipped arrows now convert into regular arrows when dropping as an item after hitting an entity
- fishing bobbers now pull the root vehicle of hooked entities

------------------------------------------------------
Version 1.21.4-r5
------------------------------------------------------
- fix https://github.com/MoriyaShiine/enchancement/issues/229
- fix infinite dash exploit
- fix meteor ignoring bury conditions
- sticky wall jump fall reduction is now dependent on the strength of the jump

------------------------------------------------------
Version 1.21.4-r4
------------------------------------------------------
- massively optimize projectile loading model replacement rendering

------------------------------------------------------
Version 1.21.4-r3
------------------------------------------------------
- merge https://github.com/MoriyaShiine/enchancement/pull/222
- fix https://github.com/MoriyaShiine/enchancement/issues/223
- fix https://github.com/MoriyaShiine/enchancement/issues/227
- fix https://github.com/MoriyaShiine/enchancement/issues/228
- fix trailing lolcat comma
- fix desyncs with several enchantments
- fix slam sometimes not negating fall damage
- fix bounce sound not playing
- fix brimstone not triggering entity killed advancements
- fix rare crash with fell trees component combined with other tree felling mods
- migrate inverted bounce status to component
- projectiles that bypass armor now have much greater damage falloff when bypassing invulnerability frames
- assimilation no longer eats disallowed food while in offhand
- amphibious now reduces wet timer when using riptide by 3 seconds
- dash is now slightly weaker
- gale no longer automatically activates when holding jump
- gale now allows you to briefly glide when holding jump
- sliding and slamming now have visual indicators
- bounce now charges slightly faster
- buoy now negates fall damage when landing on any fluid
- buoy now reduces fire time from lava (15 -> 2 seconds)
- chaos now works with all persistent projectiles
- riptide is now slightly stronger with single level mode enabled
- riptide no longer has water drag
- scatter can now be interrupted
- bosses can no longer be disarmed
- maces now deal more damage per block fallen
- animal armor can now be enchanted with boots enchantments
- enchanted armor now has additional damage reduction

------------------------------------------------------
Version 1.21.4-r2
------------------------------------------------------
- merge https://github.com/MoriyaShiine/enchancement/pull/215
- fix https://github.com/MoriyaShiine/enchancement/issues/220

------------------------------------------------------
Version 1.21.4-r1
------------------------------------------------------
- update to 1.21.4

------------------------------------------------------
Version 1.21.2-r6
------------------------------------------------------
- fix brimstone not working when backed up against a block
- disarm now has a cooldown on the user when successfully used, and now applies cooldown on the target for longer
- disarm now prioritizes active item before mainhand and offhand
- grapple no longer increases bouncy strength
- slamming is now canceled by honey effects
- split scatter shot cooldown into own component

------------------------------------------------------
Version 1.21.2-r5
------------------------------------------------------
- fix mod projectiles not rendering from certain angles
- brimstone and life drain damage sources now bypass resistance
- increase slide speed
- movement enchantments now scale properly with attribute modifiers such as from swiftness or slowness

------------------------------------------------------
Version 1.21.2-r4
------------------------------------------------------
- merge https://github.com/MoriyaShiine/enchancement/pull/208
- merge https://github.com/MoriyaShiine/enchancement/pull/209
- fix https://github.com/MoriyaShiine/enchancement/issues/206
- code cleanup

------------------------------------------------------
Version 1.21.2-r3
------------------------------------------------------
- merge https://github.com/MoriyaShiine/enchancement/pull/205
- honey trail duration now scales with level
- slamming is now canceled by flying, gliding, riding a vehicle, or climbing

------------------------------------------------------
Version 1.21.2-r2
------------------------------------------------------
- merge https://github.com/MoriyaShiine/enchancement/pull/204
- enchantments with empty description translations no longer attempt to render
- overhauled enchanting table descriptions now append a dash to be consistent with item descriptions

------------------------------------------------------
Version 1.21.2-r1
------------------------------------------------------
- update to 1.21.2
- fix https://github.com/MoriyaShiine/enchancement/issues/203

------------------------------------------------------
Version 1.21-r12
------------------------------------------------------
- fix eruption effect fire applying for significantly longer than intended
- fix `enchancement:always_selectable` enchantment tag not functioning
- add non-treasure overhaul mode config option
- apply random status effect now requires less charge for positive effects
- over-overkill is now more difficult to obtain
- localize default enchanting material item tag

------------------------------------------------------
Version 1.21-r11
------------------------------------------------------
- perception now works with shaders and true darkness

------------------------------------------------------
Version 1.21-r10
------------------------------------------------------
- fix https://github.com/MoriyaShiine/enchancement/issues/202

------------------------------------------------------
Version 1.21-r9
------------------------------------------------------
- fix crash with empty stacks in enchanting table
- add default enchanting material
- strafe now only requires one press to activate by default
- add inverted bounce option
- rename some config options, keybindings, and components
- update Russian translation (thanks BackupCup!)
- update Turkish translation (thanks Hexasan!)

------------------------------------------------------
Version 1.21-r8
------------------------------------------------------
- fix https://github.com/MoriyaShiine/enchancement/issues/201
- fix frozen guardians acting weird
- sticky no longer makes (and now clears) honey spots in fluids

------------------------------------------------------
Version 1.21-r7
------------------------------------------------------
- fix instant damage and instant health being more potent than expected when applied without a tipped arrow

------------------------------------------------------
Version 1.21-r6
------------------------------------------------------
- fix modify detection range crash

------------------------------------------------------
Version 1.21-r5
------------------------------------------------------
- fix unbound value and missing key crashes
- projectile damage falloff now applies to tipped arrows with instant health and instant damage

------------------------------------------------------
Version 1.21-r4
------------------------------------------------------
- don't crash when encountering an enchantment without a translation key

------------------------------------------------------
Version 1.21-r3
------------------------------------------------------
- fix vaults crashing and add cleaner replacement logic
- add extracting compat for diamond in the rough, malum, nature's spirit, and spelunkery

------------------------------------------------------
Version 1.21-r2
------------------------------------------------------
- merge https://github.com/MoriyaShiine/enchancement/pull/199
- fix multiply charge time component with porting lib
- sticky can no longer slide on ice

------------------------------------------------------
Version 1.21-r1
------------------------------------------------------
- update to 1.21
- fix https://github.com/MoriyaShiine/enchancement/issues/184
- update russian translation (thanks BackupCup!)
- rebalance a significant amount of the mod, please reread the readme/description and try things out! the following list contains some of the major changes
- add sticky enchantment
- add meteor enchantment
- add thunderstruck enchantment
- molten can now be applied to all mining tools
- adrenaline is now a chestplate enchantment
- gale is now a leggings enchantment
- brimstone is no longer hitscan and can be heard/seen approaching
- projectiles are now shot faster and take entity velocity into account to artificially increase target hitboxes
- condense many config options to reduce clutter

------------------------------------------------------
Version 1.20.6-r7
------------------------------------------------------
- fix https://github.com/MoriyaShiine/enchancement/issues/180

------------------------------------------------------
Version 1.20.6-r6
------------------------------------------------------
- slide no longer sets velocity and instead adds velocity; cobwebs, ice, and other blocks now affect sliding
- slide now skips on water if you have buoy
- slamming is now followed by sliding if holding slide key and not holding jump key
- slamming on pointed dripstone now instantly kills you
- increase sliding camera height slightly
- fix step height modifiers stacking

------------------------------------------------------
Version 1.20.6-r5
------------------------------------------------------
- merge https://github.com/MoriyaShiine/enchancement/pull/190
- fix https://github.com/MoriyaShiine/enchancement/issues/189
- extended water (amphibious/buoy) now lasts for 10 seconds instead of 8
- extended water is now applied from all potions, not just splash water, and lasts for 30 seconds
- scatter in creative mode now automatically charges with amethyst shards

------------------------------------------------------
Version 1.20.6-r4
------------------------------------------------------
- merge https://github.com/MoriyaShiine/enchancement/pull/185
- merge https://github.com/MoriyaShiine/enchancement/pull/186
- merge https://github.com/MoriyaShiine/enchancement/pull/187
- merge https://github.com/MoriyaShiine/enchancement/pull/188
- add enchancement:always_selectable enchantment tag
- rename enchancement:unselectable enchantment tag to enchancement:never_selectable
- add mace enchantment descriptions
- allowTreasureEnchantmentsInEnchantingTable is now set to true by default
- fix creative crash with enchantments added by feature flags
- fix scatter not having a cooldown
- fix sweeping_edge enchantment description key

------------------------------------------------------
Version 1.20.6-r3
------------------------------------------------------
- fix renaming items in an anvil removing enchantments

------------------------------------------------------
Version 1.20.6-r2
------------------------------------------------------
- wolf armor now has durability

------------------------------------------------------
Version 1.20.6-r1
------------------------------------------------------
- update to 1.20.6
- refactor some config options
- add toggles for chestplate air mobility and trident loyalty + remove efficiency enchantment and make it toggleable for all enchanted tools
- lumberjack now modifies mining speed depending on the size of the tree
- gale now cycles between 16 different colors if you have higher levels
- mod projectiles can no longer hit entities currently being ridden by the user
