"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
"""

import sys
import os

# Add the project root to the Python path to ensure imports work correctly
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)) + "/..")

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the game can be instantiated and run without errors.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify that the game can be run without exceptions
    # Note: This test doesn't actually run the full game loop
    # but ensures the components can be called
    try:
        # Call each method once to ensure they exist and don't throw immediate errors
        game._tank.move()
        game._tank.fire()
        game._projectile.move()
        game._projectile.interact()
        game._collision.detect()
        game._state.update()
    except Exception as e:
        assert False, f"Unexpected exception when calling game components: {e}"


def test_core_collision_rule():
    """
    Test one small core rule: collision detection between tank and projectile.
    
    This test verifies the collision detection logic works correctly
    with simple test cases.
    """
    # Create test objects
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    collision_detector = Collision()
    
    # Test case 1: Tank and projectile are close enough to collide
    result = collision_detector.detect(tank, [projectile])
    assert result is True, "Tank and projectile should collide when within threshold"
    
    # Test case 2: Tank and projectile are far apart, no collision
    projectile_far = Projectile(position=(2.0, 2.0))
    result = collision_detector.detect(tank, [projectile_far])
    assert result is False, "Tank and projectile should not collide when far apart"
    
    # Test case 3: Multiple projectiles, one collides
    projectile_near = Projectile(position=(0.8, 0.8))
    projectile_far = Projectile(position=(2.0, 2.0))
    result = collision_detector.detect(tank, [projectile_far, projectile_near])
    assert result is True, "Should detect collision when at least one projectile is close"
    
    # Test case 4: No projectiles
    result = collision_detector.detect(tank, [])
    assert result is False, "Should return False when no projectiles exist"


def test_game_state_management():
    """
    Test basic game state management functionality.
    
    This test verifies that the state manager can be initialized and updated.
    """
    # Create a state manager
    state_manager = State()
    
    # Verify initial state
    initial_state = state_manager.game_state
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["level"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["winner"] is None
    
    # Test updating state
    state_manager.set_score(100)
    state_manager.set_health(50)
    state_manager.set_level(2)
    state_manager.set_game_over(True)
    state_manager.set_winner("Player")
    
    # Verify updated state
    updated_state = state_manager.game_state
    assert updated_state["score"] == 100
    assert updated_state["health"] == 50
    assert updated_state["level"] == 2
    assert updated_state["game_over"] is True
    assert updated_state["winner"] == "Player"
    
    # Test update method behavior
    state_manager.set_health(0)
    state_manager.update()
    final_state = state_manager.game_state
    assert final_state["game_over"] is True
    assert final_state["winner"] == "Enemy"