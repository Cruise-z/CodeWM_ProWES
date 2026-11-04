"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game implementation.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify that all required components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, type(None))  # Should be None initially
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(distance=1.0)
    
    # Verify position changed (simplified movement logic)
    assert tank.x > initial_x
    assert tank.y > initial_y


def test_tank_firing():
    """Test that tank can fire a projectile."""
    tank = Tank(x=10.0, y=10.0, direction=45.0)
    
    # Fire projectile
    projectile = tank.fire()
    
    # Verify projectile was created
    assert isinstance(projectile, Projectile)
    
    # Verify projectile starts at tank's position
    assert projectile.x == tank.x
    assert projectile.y == tank.y
    assert projectile.direction == tank.direction


def test_projectile_movement():
    """Test basic projectile movement."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=1.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Verify position changed (simplified movement logic)
    assert projectile.x > initial_x
    assert projectile.y > initial_y


def test_collision_detection():
    """Test basic collision detection functionality."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=0.5, y=0.5, direction=0.0, speed=1.0)
    
    collision = Collision()
    
    # Test collision detection (should detect collision due to close proximity)
    result = collision.detect(tank, projectile)
    
    # With default collision distance of 1.0, these positions should collide
    assert result is True


def test_game_state_management():
    """Test basic game state management."""
    state = State()
    
    # Verify initial state
    assert state.get_round_number() == 1
    assert state.is_game_over() is False
    assert state.get_game_status() == "playing"
    
    # Test adding score
    state.add_score("player", 10)
    scores = state.get_scores()
    assert scores["player"] == 10
    
    # Test ending game
    state.end_game()
    assert state.is_game_over() is True
    assert state.get_game_status() == "game_over"
    
    # Test resetting state
    state.reset()
    assert state.get_round_number() == 1
    assert state.is_game_over() is False
    assert state.get_game_status() == "playing"
    assert state.get_scores()["player"] == 0


def test_runtime_wiring():
    """Test that all components can be wired together properly."""
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Create game with these components
    game = Game()
    
    # Verify that we can access all components through the game
    assert game.tank is not None
    assert game.projectile is None  # Initially no projectile
    assert game.collision is not None
    assert game.state is not None
    
    # Test that we can call methods on each component
    game.tank.move()
    fired_projectile = game.tank.fire()
    assert fired_projectile is not None
    
    game.projectile = fired_projectile
    game.projectile.move()
    
    collision_result = game.collision.detect(game.tank, game.projectile)
    assert isinstance(collision_result, bool)
    
    game.state.update()
    
    # All operations completed without error
    assert True