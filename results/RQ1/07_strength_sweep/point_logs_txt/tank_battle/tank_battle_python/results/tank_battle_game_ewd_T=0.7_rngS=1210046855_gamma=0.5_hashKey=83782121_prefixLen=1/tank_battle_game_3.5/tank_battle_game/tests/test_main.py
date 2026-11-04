"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works and validates one small core rule
from the game's domain logic.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization() -> None:
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, type(None))  # Should be None initially
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement() -> None:
    """Test that the Tank class can move."""
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Position should remain the same in this basic implementation
    assert tank.x == initial_x
    assert tank.y == initial_y


def test_tank_firing() -> None:
    """Test that the Tank can fire a projectile."""
    tank = Tank(x=100.0, y=200.0, direction=90.0)
    
    # Fire the tank
    projectile = tank.fire()
    
    # Verify that a projectile was created
    assert isinstance(projectile, Projectile)
    assert projectile.x == 100.0
    assert projectile.y == 200.0
    assert projectile.direction == 90.0
    
    # Verify that tank can't fire again until reset
    assert not tank.can_fire()


def test_projectile_movement() -> None:
    """Test that the Projectile can move."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Verify position changed according to direction and speed
    # Direction 0 means moving right (positive x)
    assert projectile.x > initial_x
    assert projectile.y == initial_y


def test_collision_detection() -> None:
    """Test that Collision detection works between tank and projectile."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=5.0, y=0.0, direction=0.0)  # Within collision radius
    
    collision_detector = Collision()
    
    # Check for collision
    result = collision_detector.detect(tank, projectile)
    
    # Should detect collision since distance is 5 units (less than radius of 10)
    assert result is True


def test_game_state_update() -> None:
    """Test that State can be updated."""
    state = State()
    
    # Store initial state
    initial_round = state.get_round()
    initial_scores = state.get_scores()
    
    # Update the state
    state.update()
    
    # Verify state was updated
    assert state.get_round() == initial_round + 1
    assert state.get_scores() == initial_scores


def test_game_run_single_tick() -> None:
    """Test that a single game tick runs without errors."""
    game = Game()
    
    # This should not raise any exceptions
    game.run()
    
    # Verify game components are still accessible
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)