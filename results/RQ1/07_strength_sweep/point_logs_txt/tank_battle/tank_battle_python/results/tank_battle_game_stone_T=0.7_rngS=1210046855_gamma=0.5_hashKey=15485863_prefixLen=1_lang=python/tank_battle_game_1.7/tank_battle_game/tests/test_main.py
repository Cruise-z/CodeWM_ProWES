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
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify that all required components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank class can move properly."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(distance=1.0)
    
    # Verify position changed as expected
    assert tank.x == initial_x + 0.1
    assert tank.y == initial_y + 0.1


def test_projectile_movement():
    """Test that the Projectile class can move properly."""
    projectile = Projectile(x=0.0, y=0.0, direction=0.0, speed=1.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move(distance=1.0)
    
    # Verify position changed as expected
    assert projectile.x == initial_x + 0.1
    assert projectile.y == initial_y + 0.1


def test_collision_detection():
    """Test that the Collision class can detect collisions properly."""
    collision = Collision()
    
    # Create two objects that are close enough to collide
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=0.3, y=0.3, direction=0.0, speed=1.0)
    
    # Verify collision is detected
    assert collision.detect(tank, projectile) is True
    
    # Create two objects that are far apart
    tank2 = Tank(x=0.0, y=0.0, direction=0.0)
    projectile2 = Projectile(x=1.0, y=1.0, direction=0.0, speed=1.0)
    
    # Verify no collision is detected
    assert collision.detect(tank2, projectile2) is False


def test_game_loop_elements():
    """Test that the main game loop elements work together correctly."""
    game = Game()
    
    # Verify that we can call all the methods without errors
    # These are the methods called in the game loop
    game.tank.move()
    game.tank.fire()
    game.projectile.move()
    game.projectile.interact()
    game.collision.detect(game.tank, game.projectile)
    game.state.update(game.tank, game.projectile, game.collision)
    
    # Verify state was updated
    state = game.state.get_state()
    assert state['score'] >= 1
    assert isinstance(state['is_game_over'], bool)


def test_headless_friendly_protocol():
    """Test that the protocol is headless-friendly by ensuring all dependencies are properly wired."""
    # Import and test the main function directly
    from Main import main
    
    # Call main function and verify it returns expected result
    result = main()
    assert result == "Game started successfully"
    
    # Verify that all modules imported correctly
    assert hasattr(Game, '__init__')
    assert hasattr(Tank, 'move')
    assert hasattr(Projectile, 'move')
    assert hasattr(Collision, 'detect')
    assert hasattr(State, 'update')