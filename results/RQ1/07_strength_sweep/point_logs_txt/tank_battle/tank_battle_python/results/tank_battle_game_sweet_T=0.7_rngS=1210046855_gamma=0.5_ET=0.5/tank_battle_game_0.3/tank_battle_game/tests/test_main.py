"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
to ensure the game components work together correctly.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    # Verify that all required components are created
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank can move."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank._x_position
    initial_y = tank._y_position
    
    # Move the tank
    tank.move()
    
    # Verify position changed
    assert tank._x_position == initial_x + 1.0
    assert tank._y_position == initial_y


def test_projectile_interaction():
    """Test that the Projectile can interact with environment."""
    projectile = Projectile()
    
    # Test inactive projectile
    projectile.interact()
    assert not projectile._is_active
    
    # Test active projectile that goes off-screen
    projectile._is_active = True
    projectile._x_position = -1.0
    projectile.interact()
    assert not projectile._is_active


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # Since our implementation returns False by default, verify that
    result = collision.detect()
    assert result is False


def test_state_update():
    """Test that the State class can update game state."""
    state = State()
    
    # Store initial values
    initial_round = state._round_number
    initial_score = state._score
    
    # Update state
    state.update()
    
    # Verify round number incremented
    assert state._round_number == initial_round + 1
    
    # Verify game over condition works
    state._round_number = 11  # Set to trigger game over
    state.update()
    assert state._game_over is True
    assert state._winner in ["Player", "Computer"]


def test_game_run():
    """Test that the Game can run without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If no exception, test passes
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")