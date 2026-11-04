"""
Protocol test for the tank battle game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule from the game logic.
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
    
    # Check that all required components are initialized
    assert isinstance(game.tank, Tank)
    assert game.projectile is None
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move properly."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Check that position has changed
    assert tank.x > initial_x
    assert tank.y == initial_y


def test_tank_firing():
    """Test that the Tank class can fire projectiles."""
    tank = Tank()
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Check that projectile was created and tank state updated
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert tank.is_firing is True
    assert tank.can_fire_flag is False


def test_projectile_movement():
    """Test that the Projectile class moves properly."""
    projectile = Projectile(0.0, 0.0)
    
    # Store initial position
    initial_x = projectile.x
    
    # Move the projectile
    projectile.move()
    
    # Check that position has changed
    assert projectile.x > initial_x


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    tank = Tank()
    projectile = Projectile(0.0, 0.0)
    
    # Create collision detector
    collision = Collision()
    
    # Check collision with active projectile at same position
    result = collision.detect(tank, projectile)
    
    # For this test, we expect collision to be False since projectile 
    # is at (0,0) but our collision logic assumes tank is at (0,0) 
    # and uses a fixed collision distance
    # With the current implementation, the distance squared will be 0
    # which is <= 100 (10^2), so we expect collision to be True
    # But actually, in current logic tank_x=0, proj_x=0, so distance = 0
    # So distance squared = 0 <= 100, thus collision should be True
    # However, in actual gameplay tank may have moved, but here we test
    # the base case
    expected = True  # Based on our simple collision implementation
    assert result == expected


def test_game_state_management():
    """Test that the State class manages game state properly."""
    state = State()
    
    # Check initial state
    assert state.score == 0
    assert state.game_over is False
    
    # Initialize state
    state.initialize()
    assert state.score == 0
    assert state.game_over is False
    
    # Update score
    state.update_score()
    assert state.score == 1
    
    # Check game over status
    assert state.is_game_over() is False
    state.set_game_over()
    assert state.is_game_over() is True
    assert state.get_score() == 1


def test_runtime_wiring():
    """Test that all components can work together as a system."""
    # This test ensures that our basic runtime setup works
    game = Game()
    
    # Check that we can access all components through the game
    assert game.tank is not None
    assert game.collision is not None
    assert game.state is not None
    
    # Check that we can call basic methods without error
    # Note: We're not testing full game loop here due to complexity
    # but just ensuring basic wiring works
    
    # Test that tank movement doesn't throw exceptions
    game.tank.move()
    
    # Test that tank firing doesn't throw exceptions  
    projectile = game.tank.fire()
    
    # If projectile was fired, test its properties
    if projectile:
        assert projectile.is_active() is True
        projectile.move()
        projectile.interact()
        
    # Test that collision detection doesn't throw exceptions
    result = game.collision.detect(game.tank, projectile)
    assert isinstance(result, bool)
    
    # Test that state updates don't throw exceptions
    game.state.initialize()
    game.state.update_score()
    game.state.update()
    
    # Check final state
    assert game.state.get_score() == 1