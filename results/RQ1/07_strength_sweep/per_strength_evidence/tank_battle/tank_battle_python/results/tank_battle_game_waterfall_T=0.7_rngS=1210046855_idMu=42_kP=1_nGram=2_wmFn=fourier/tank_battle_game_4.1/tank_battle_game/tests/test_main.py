"""
Protocol test for the tank battle game.

This module contains the protocol-level test that validates the basic
runtime wiring and one small core rule of the tank battle game.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """
    Test that the Game class can be initialized successfully.
    
    This test ensures that the Game object can be created without errors
    and that all its required components are properly instantiated.
    """
    # Create a Game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_tank_movement():
    """
    Test that the Tank class can move properly.
    
    This test verifies that the tank's move method updates its position
    correctly based on its direction.
    """
    # Create a tank instance
    tank = Tank()
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Verify position has changed
    assert tank.x != initial_x or tank.y != initial_y


def test_projectile_creation():
    """
    Test that Projectiles are created correctly.
    
    This test ensures that Projectiles are initialized with correct
    position and direction values.
    """
    # Create a projectile
    projectile = Projectile(10.0, 20.0, 1.0)
    
    # Verify initial properties
    assert projectile.x == 10.0
    assert projectile.y == 20.0
    assert projectile.direction == 1.0
    assert projectile.speed == 2.0


def test_collision_detection():
    """
    Test that collision detection works correctly.
    
    This test verifies that the collision system can detect when a tank
    and projectile are close enough to collide.
    """
    # Create a tank and projectile at the same position
    tank = Tank()
    projectile = Projectile(tank.x, tank.y, 1.0)
    
    # Create collision detector
    collision = Collision()
    
    # Check for collision - should be true since they're at the same position
    result = collision.detect(tank, projectile)
    assert result is True


def test_state_management():
    """
    Test that game state can be initialized and updated.
    
    This test ensures that the State class correctly manages game state
    including score tracking and game over conditions.
    """
    # Create a state instance
    state = State()
    
    # Initialize state
    state.initialize()
    
    # Verify initial state
    assert state.score == 0
    assert state.game_over is False
    
    # Update score
    state.update_score()
    assert state.score == 1
    
    # Check game over status
    assert state.is_game_over() is False


def test_runtime_wiring():
    """
    Test that all components can work together as a complete system.
    
    This test ensures that the main runtime wiring works correctly
    by creating a complete game cycle.
    """
    # Create a full game instance
    game = Game()
    
    # Verify all components exist
    assert game.tank is not None
    assert game.collision is not None
    assert game.state is not None
    
    # Verify initial projectile is None
    assert game.projectile is None
    
    # Run one iteration of game loop
    # We can't fully test the run() method due to the while loop,
    # but we can test that it doesn't throw exceptions
    try:
        # Just verify we can access the components without error
        tank = game.tank
        projectile = game.projectile
        collision = game.collision
        state = game.state
        
        # Verify basic operations work
        tank.move()
        tank.can_fire()
        
        # Check that collision detection doesn't throw
        if projectile:
            collision.detect(tank, projectile)
        else:
            # Test with no projectile
            collision.detect(tank, None)
            
        # Check that state updates don't throw
        state.update()
        
    except Exception as e:
        pytest.fail(f"Runtime wiring failed with exception: {e}")