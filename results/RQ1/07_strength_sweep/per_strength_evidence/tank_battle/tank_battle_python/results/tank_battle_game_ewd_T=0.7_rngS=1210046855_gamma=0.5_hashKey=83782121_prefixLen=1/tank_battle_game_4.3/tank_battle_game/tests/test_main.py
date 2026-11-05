"""
Protocol test for the tank battle game.

This test ensures the basic runtime wiring works and validates one small core rule
as required by the protocol specification.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all components are properly initialized
    assert game._tank is not None
    assert game._projectile is not None
    assert game._collision is not None
    assert game._state is not None


def test_tank_movement():
    """Test that Tank can move properly."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_y = tank._y
    
    # Move the tank
    tank.move(distance=5.0)
    
    # Verify the tank moved correctly
    assert tank._y == initial_y + 5.0


def test_projectile_activation():
    """Test that Projectile can be activated and deactivated."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, active=False)
    
    # Verify initial state
    assert not projectile.is_active()
    
    # Activate the projectile
    projectile.set_active(True)
    
    # Verify activation worked
    assert projectile.is_active()
    
    # Deactivate the projectile
    projectile.set_active(False)
    
    # Verify deactivation worked
    assert not projectile.is_active()


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Create a tank at position (0, 0)
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Create a projectile at the same position
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, active=True)
    
    # Check for collision - should detect collision since both are at (0, 0)
    result = collision.detect(projectile, tank)
    assert result is True


def test_game_run_method():
    """Test that the Game.run() method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Verify initial state
    game_state = state.get_state()
    assert game_state['score'] == 0
    assert game_state['level'] == 1
    assert game_state['lives'] == 3
    assert game_state['game_over'] is False
    assert game_state['winner'] is None
    
    # Increment score
    state.increment_score(100)
    assert state.get_score() == 100
    
    # Decrement lives
    state.decrement_lives()
    assert state.get_lives() == 2
    
    # Check game over condition
    state.set_state({'lives': 0})
    assert state.is_game_over() is True
    assert state.get_winner() is None
    
    # Check win condition
    state.set_state({'score': 1000, 'lives': 1})
    assert state.get_winner() == 'player'