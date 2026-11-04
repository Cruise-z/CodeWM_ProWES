"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the game components can be imported and instantiated properly,
and that the core game logic flows as expected.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_components_can_be_imported_and_instantiated():
    """
    Test that all game components can be imported and instantiated correctly.
    
    This test verifies the basic runtime wiring by ensuring that all
    required classes can be imported and created without errors.
    """
    # Test that Game can be instantiated
    game = Game()
    assert isinstance(game, Game)
    
    # Test that Tank can be instantiated
    tank = Tank()
    assert isinstance(tank, Tank)
    
    # Test that Projectile can be instantiated
    projectile = Projectile()
    assert isinstance(projectile, Projectile)
    
    # Test that Collision can be instantiated
    collision = Collision()
    assert isinstance(collision, Collision)
    
    # Test that State can be instantiated
    state = State()
    assert isinstance(state, State)


def test_game_run_method_executes_without_error():
    """
    Test that the Game.run() method executes without throwing exceptions.
    
    This is a basic smoke test to ensure the main game loop doesn't crash
    on simple execution.
    """
    # Create a game instance
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_tank_movement_and_firing():
    """
    Test that Tank movement and firing functionality works as expected.
    
    This test validates one small core rule: tank movement and firing behavior.
    """
    # Create a tank at position (0, 0) facing direction 0
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Verify initial position
    assert tank._x == 0.0
    assert tank._y == 0.0
    assert tank._direction == 0.0
    
    # Move the tank
    tank.move(distance=2.0)
    
    # Verify updated position (should be moved by 0.2 in both directions)
    assert tank._x == 0.2
    assert tank._y == 0.2
    
    # Fire a projectile
    result = tank.fire()
    
    # Verify firing returns expected result
    assert result == "Projectile fired"


def test_projectile_movement_and_interaction():
    """
    Test that Projectile movement and interaction functionality works as expected.
    
    This test validates one small core rule: projectile movement and interaction behavior.
    """
    # Create a projectile at position (0, 0) moving in direction 0 at speed 2.0
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=2.0)
    
    # Verify initial position and speed
    assert projectile._x == 0.0
    assert projectile._y == 0.0
    assert projectile._speed == 2.0
    
    # Move the projectile
    projectile.move(distance=3.0)
    
    # Verify updated position (should be moved by 0.6 in both directions due to speed 2.0)
    assert projectile._x == 0.6
    assert projectile._y == 0.6
    
    # Interact with environment
    result = projectile.interact()
    
    # Verify interaction returns expected result
    assert result == "Projectile interacted with environment"


def test_collision_detection():
    """
    Test that Collision detection works correctly.
    
    This test validates one small core rule: collision detection logic.
    """
    # Create a collision detector
    collision = Collision()
    
    # Test collision detection between two points that are close enough
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.5)
    
    # With default radius of 1.0, these should collide
    result = collision.detect(tank_pos, proj_pos, collision_radius=1.0)
    assert result is True
    
    # Test collision detection with points that are too far apart
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 2.0)
    
    # With default radius of 1.0, these should not collide
    result = collision.detect(tank_pos, proj_pos, collision_radius=1.0)
    assert result is False
    
    # Test multiple collision detection
    positions = [(0.0, 0.0), (1.0, 1.0), (2.0, 2.0)]
    target_pos = (0.5, 0.5)
    
    results = collision.detect_multiple(positions, target_pos, collision_radius=1.0)
    expected = [True, True, False]
    assert results == expected


def test_game_state_management():
    """
    Test that State management works correctly.
    
    This test validates one small core rule: game state updates and management.
    """
    # Create a state manager
    state = State()
    
    # Verify initial state
    initial_state = state.get_state()
    expected_initial = {
        "score": 0,
        "health": 100,
        "level": 1,
        "game_over": False,
        "winner": None
    }
    assert initial_state == expected_initial
    
    # Update state with collision detected and projectile fired
    state.update(collision_detected=True, projectile_fired=True, tank_health=80)
    
    # Verify updated state
    updated_state = state.get_state()
    expected_updated = {
        "score": 10,  # Should increase by 10
        "health": 80,  # Should decrease to 80
        "level": 1,
        "game_over": False,
        "winner": None
    }
    assert updated_state == expected_updated
    
    # Reset state
    state.reset()
    
    # Verify reset state
    reset_state = state.get_state()
    assert reset_state == expected_initial