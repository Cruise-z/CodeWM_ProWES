"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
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
    
    # Verify that all required components are initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    assert game._projectile is None


def test_tank_movement():
    """Test that the Tank class can move."""
    tank = Tank()
    
    # The move method should not raise an exception
    try:
        tank.move()
        assert True  # If we reach here, no exception was raised
    except Exception:
        pytest.fail("Tank.move() should not raise an exception")


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank()
    
    # The fire method should return a Projectile when can_fire returns True
    projectile = tank.fire()
    
    assert isinstance(projectile, Projectile)


def test_projectile_movement():
    """Test that the Projectile class can move."""
    projectile = Projectile(0.0, 0.0)
    
    # Store initial position
    initial_x, initial_y = projectile.get_position()
    
    # Move the projectile
    projectile.move()
    
    # Check that position has changed
    new_x, new_y = projectile.get_position()
    
    assert new_x > initial_x
    assert new_y == initial_y  # Y position should remain the same


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    tank = Tank()
    projectile = Projectile(0.0, 0.0)
    
    # The detect method should not raise an exception
    try:
        result = collision.detect(projectile, tank)
        assert isinstance(result, bool)
    except Exception:
        pytest.fail("Collision.detect() should not raise an exception")


def test_state_management():
    """Test that the State class can manage game state."""
    state = State()
    
    # Test initialization
    state.initialize()
    assert state.get_score() == 0
    assert state.is_game_over() is False
    
    # Test score update
    state.update_score(10)
    assert state.get_score() == 10
    
    # Test state update
    state.update()
    assert state.is_game_over() is False  # Should not be game over yet
    
    # Test game over condition
    state.update_score(1000)
    state.update()
    assert state.is_game_over() is True


def test_game_run():
    """Test that the Game.run() method executes without error."""
    game = Game()
    
    # This test mainly ensures that the game can be run without crashing
    # Since the actual game loop contains print statements and simple logic,
    # we're mainly testing that it doesn't raise exceptions
    try:
        result = game.run()
        assert result == "Game finished"
    except Exception:
        pytest.fail("Game.run() should not raise an exception")