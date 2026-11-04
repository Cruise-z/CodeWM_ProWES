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
    assert tank.x != initial_x or tank.y != initial_y


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank()
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Check that a projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Check that firing flag is reset
    assert not tank.can_fire()


def test_projectile_movement():
    """Test that the Projectile class can move properly."""
    projectile = Projectile(0.0, 0.0, 1.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Check that position has changed
    assert projectile.x != initial_x or projectile.y != initial_y


def test_collision_detection():
    """Test that the Collision class can detect collisions properly."""
    tank = Tank()
    projectile = Projectile(tank.x, tank.y, 1.0)
    
    collision = Collision()
    
    # Check collision detection
    result = collision.detect(tank, projectile)
    
    # Since projectile is at the same position as tank, there should be a collision
    assert result is True


def test_game_state_updates():
    """Test that the State class can update score and manage game over condition."""
    state = State()
    
    # Initialize state
    state.initialize()
    
    # Check initial score
    assert state.get_score() == 0
    
    # Update score
    state.update_score()
    
    # Check updated score
    assert state.get_score() == 1
    
    # Check that game is not over initially
    assert not state.is_game_over()
    
    # Set game over
    state.set_game_over()
    
    # Check that game is over
    assert state.is_game_over()


def test_runtime_wiring():
    """Test basic runtime wiring by creating and running a minimal game instance."""
    # This test ensures that all the imported modules work together correctly
    # without any circular imports or missing dependencies
    
    # Import all modules to ensure they can be imported
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances to verify everything works together
    game = Game()
    tank = Tank()
    projectile = Projectile(0.0, 0.0, 1.0)
    collision = Collision()
    state = State()
    
    # Verify all instances were created correctly
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)