"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization() -> None:
    """
    Test that the Game class can be initialized successfully.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement_and_firing() -> None:
    """
    Test that the Tank can move and fire.
    
    This tests one small core rule: tank movement and firing functionality.
    """
    # Create a tank instance
    tank = Tank()
    
    # Verify initial state
    assert tank._position == (0.0, 0.0)
    assert tank._is_firing is False
    
    # Test movement
    tank.move()
    # Movement is currently a no-op, so position should remain the same
    assert tank._position == (0.0, 0.0)
    
    # Test firing
    tank.fire()
    assert tank._is_firing is True


def test_projectile_behavior() -> None:
    """
    Test that the Projectile can move and interact.
    
    This tests one small core rule: projectile movement and interaction.
    """
    # Create a projectile instance
    projectile = Projectile()
    
    # Verify initial state
    assert projectile._position == (0.0, 0.0)
    assert projectile._velocity == (0.0, 0.0)
    assert projectile._is_active is False
    
    # Test movement (currently a no-op)
    projectile.move()
    assert projectile._position == (0.0, 0.0)
    
    # Test interaction (currently a no-op)
    projectile.interact()
    # No assertions needed since it's a no-op, but we verify it doesn't crash


def test_collision_detection() -> None:
    """
    Test that the Collision detector can perform detection.
    
    This tests one small core rule: collision detection functionality.
    """
    # Create a collision detector instance
    collision = Collision()
    
    # Verify initial state
    assert collision._collision_threshold == 1.0
    
    # Test collision detection (returns False in current implementation)
    result = collision.detect()
    assert result is False


def test_game_state_updates() -> None:
    """
    Test that the State manager can update game state.
    
    This tests one small core rule: game state updates.
    """
    # Create a state manager instance
    state = State()
    
    # Verify initial state
    expected_initial_state = {
        'score': 0,
        'health': 100,
        'level': 1,
        'is_game_over': False
    }
    assert state._game_state == expected_initial_state
    
    # Test state update (this modifies internal state)
    state.update()
    
    # After update, score should be incremented
    assert state._game_state['score'] == 1
    
    # Health should remain the same
    assert state._game_state['health'] == 100
    
    # Level should remain the same
    assert state._game_state['level'] == 1
    
    # Game over should remain false
    assert state._game_state['is_game_over'] is False


def test_game_run_method() -> None:
    """
    Test that the Game's run method executes without error.
    
    This verifies the basic runtime wiring by ensuring the main
    game loop can execute.
    """
    # Create a game instance
    game = Game()
    
    # Call the run method - it should not raise any exceptions
    try:
        game.run()
        # If we reach here, the run method executed successfully
        assert True
    except Exception as e:
        # If an exception occurred, fail the test
        pytest.fail(f"Game.run() raised an exception: {e}")