"""
Protocol test for the tank battle game.

This test file ensures that the basic runtime wiring and core game rules work correctly.
It verifies that all core modules can be imported and used together as expected.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_import() -> None:
    """Test that the Game class can be imported and instantiated."""
    game = Game()
    assert isinstance(game, Game)


def test_tank_import() -> None:
    """Test that the Tank class can be imported and instantiated."""
    tank = Tank()
    assert isinstance(tank, Tank)


def test_projectile_import() -> None:
    """Test that the Projectile class can be imported and instantiated."""
    projectile = Projectile(0.0, 0.0)
    assert isinstance(projectile, Projectile)


def test_collision_import() -> None:
    """Test that the Collision class can be imported."""
    collision = Collision()
    assert isinstance(collision, Collision)


def test_state_import() -> None:
    """Test that the State class can be imported and instantiated."""
    state = State()
    assert isinstance(state, State)


def test_basic_runtime_wiring() -> None:
    """Test basic runtime wiring by creating a complete game instance."""
    # This test ensures all core modules can be imported and connected
    game = Game()
    
    # Verify all components are properly initialized
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify component types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_simple_collision_detection() -> None:
    """Test a simple collision detection rule with known inputs."""
    # Create a tank at position (0, 0)
    tank = Tank()
    
    # Create a projectile that should collide with the tank
    # Projectile positioned at tank location (0, 0) 
    projectile = Projectile(0.0, 0.0)
    
    # Create collision detector
    collision = Collision()
    
    # Perform collision detection
    result = collision.detect(tank, projectile)
    
    # Since projectile is at tank position and both have collision bounds,
    # we expect a collision to be detected
    assert result is True


def test_tank_movement_and_firing() -> None:
    """Test tank movement and firing functionality."""
    tank = Tank()
    
    # Test initial state
    assert tank.is_alive() is True
    assert tank.get_position() == (0.0, 0.0)
    
    # Test firing logic
    projectile = tank.fire()
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Test cooldown behavior
    projectile2 = tank.fire()
    assert projectile2 is None  # Should not fire due to cooldown
    
    # Update tank to reduce cooldown
    tank.update()
    
    # Now tank should be able to fire again
    projectile3 = tank.fire()
    assert projectile3 is not None


def test_projectile_movement() -> None:
    """Test projectile movement behavior."""
    projectile = Projectile(10.0, 10.0)
    
    # Check initial position
    assert projectile.get_position() == (10.0, 10.0)
    
    # Move projectile
    projectile.move()
    
    # Check updated position
    assert projectile.get_position()[0] == 10.0  # x unchanged
    assert projectile.get_position()[1] == 15.0  # y increased by speed (5.0)


def test_game_state_management() -> None:
    """Test game state management functions."""
    state = State()
    
    # Test initialization
    state.initialize()
    assert state.is_game_over() is False
    assert state.get_score() == 0
    assert state.get_round_number() == 1
    
    # Test score updates
    state.increment_score(100)
    assert state.get_score() == 100
    
    # Test round advancement
    state.next_round()
    assert state.get_round_number() == 2
    
    # Test game over state
    state.set_game_over(True)
    assert state.is_game_over() is True