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
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')


def test_tank_creation():
    """Test that Tank objects can be created with default and custom parameters."""
    # Test default initialization
    tank = Tank()
    assert tank is not None
    assert tank.get_position() == (0.0, 0.0)
    assert tank.get_health() == 100
    
    # Test custom initialization
    custom_tank = Tank(initial_position=(10.0, 20.0), max_health=150)
    assert custom_tank.get_position() == (10.0, 20.0)
    assert custom_tank.get_health() == 150


def test_tank_movement():
    """Test that Tank objects can move correctly."""
    tank = Tank(initial_position=(0.0, 0.0))
    initial_pos = tank.get_position()
    
    # Move the tank
    tank.move((5.0, 3.0))
    new_pos = tank.get_position()
    
    assert new_pos == (5.0, 3.0)
    
    # Move again
    tank.move((-2.0, 1.0))
    final_pos = tank.get_position()
    
    assert final_pos == (3.0, 4.0)


def test_tank_firing():
    """Test that Tank objects can fire projectiles correctly."""
    tank = Tank(initial_position=(10.0, 10.0))
    
    # Fire a projectile
    proj_pos = tank.fire()
    assert proj_pos == (10.0, 10.0)
    
    # Destroy the tank and try to fire again
    tank.take_damage(100)
    assert tank.is_destroyed() == True
    
    proj_pos = tank.fire()
    assert proj_pos is None


def test_projectile_movement():
    """Test that Projectile objects can move correctly."""
    projectile = Projectile(
        initial_position=(0.0, 0.0),
        initial_velocity=(1.0, 1.0)
    )
    
    # Activate the projectile
    projectile.set_active(True)
    
    # Move the projectile
    initial_pos = projectile.get_position()
    projectile.move()
    new_pos = projectile.get_position()
    
    assert new_pos == (1.0, 1.0)
    
    # Move again
    projectile.move()
    final_pos = projectile.get_position()
    
    assert final_pos == (2.0, 2.0)


def test_projectile_interaction():
    """Test that Projectile objects can interact with Tanks correctly."""
    # Create a tank and projectile
    tank = Tank(initial_position=(0.0, 0.0))
    projectile = Projectile(
        initial_position=(5.0, 5.0),
        initial_velocity=(0.0, 0.0)
    )
    
    # Activate the projectile
    projectile.set_active(True)
    
    # Interact - should not damage tank because they're too far apart
    result = projectile.interact(tank)
    assert result is False
    assert tank.get_health() == 100
    
    # Move the projectile closer to the tank
    projectile._position = (9.0, 9.0)  # Within collision range
    
    # Interact - should damage the tank
    result = projectile.interact(tank)
    assert result is True
    assert tank.get_health() == 75
    assert projectile.get_active() is False


def test_collision_detection():
    """Test that Collision objects can detect collisions properly."""
    collision = Collision()
    
    # Create a tank and projectile
    tank = Tank(initial_position=(0.0, 0.0))
    projectile = Projectile(
        initial_position=(5.0, 5.0),
        initial_velocity=(0.0, 0.0)
    )
    
    # Test collision detection when they are far apart
    result = collision.detect_tank_projectile_collision(tank, projectile)
    assert result is False
    
    # Move the projectile closer
    projectile._position = (9.0, 9.0)  # Within collision range
    
    # Test collision detection when they are close
    result = collision.detect_tank_projectile_collision(tank, projectile)
    assert result is True
    
    # Test collision with destroyed tank
    tank.take_damage(100)
    result = collision.detect_tank_projectile_collision(tank, projectile)
    assert result is False
    
    # Test projectile wall collision (outside bounds)
    projectile2 = Projectile(initial_position=(100.0, 100.0))
    wall_bounds = (-50.0, -50.0, 50.0, 50.0)
    result = collision.detect_projectile_wall_collision(projectile2, wall_bounds)
    assert result is True
    
    # Test projectile wall collision (inside bounds)
    projectile2._position = (0.0, 0.0)
    result = collision.detect_projectile_wall_collision(projectile2, wall_bounds)
    assert result is False


def test_state_management():
    """Test that State objects can manage game state properly."""
    state = State()
    
    # Test initial state
    assert state.is_game_over() is False
    assert state.get_winner() is None
    
    # Test resetting state
    state.reset()
    assert state.is_game_over() is False
    assert state.get_winner() is None
    
    # Test game over condition (tank destroyed)
    tank = Tank(initial_position=(0.0, 0.0))
    projectile = Projectile(initial_position=(100.0, 100.0))
    collision = Collision()
    
    # Destroy the tank
    tank.take_damage(100)
    
    # Update state - game should end with opponent as winner
    state.update(tank, projectile, collision, (-100.0, -100.0, 100.0, 100.0))
    assert state.is_game_over() is True
    assert state.get_winner() == "Opponent"


def test_runtime_wiring():
    """Test that the main components work together correctly."""
    # This test ensures the core modules can be imported and used together
    game = Game()
    
    # Verify that all expected components are accessible
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify that the game can be run (this would be more comprehensive in a full game loop)
    # For now, we just ensure no exceptions are thrown during initialization
    try:
        # Call run method (it's empty in current implementation, but should not throw)
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception:
        assert False, "Game.run() should not raise an exception"