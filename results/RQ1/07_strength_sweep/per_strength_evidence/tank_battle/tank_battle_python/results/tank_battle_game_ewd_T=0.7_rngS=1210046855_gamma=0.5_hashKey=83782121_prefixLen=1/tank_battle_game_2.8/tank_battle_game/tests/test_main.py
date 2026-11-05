"""
Protocol test for the tank battle game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule of the game.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the game initializes correctly with all required components."""
    # Arrange & Act
    game = Game()
    
    # Assert
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_game_run_method_exists():
    """Test that the game run method can be called without errors."""
    # Arrange
    game = Game()
    
    # Act & Assert
    # This should not raise any exceptions
    game.run()


def test_tank_movement_and_firing():
    """Test that tank movement and firing methods exist and can be called."""
    # Arrange
    tank = Tank()
    
    # Act & Assert
    # These methods should exist and not raise exceptions
    tank.move()
    tank.fire()


def test_projectile_movement_and_interaction():
    """Test that projectile movement and interaction methods exist and can be called."""
    # Arrange
    projectile = Projectile()
    
    # Act & Assert
    # These methods should exist and not raise exceptions
    projectile.move()
    projectile.interact()


def test_collision_detection():
    """Test that collision detection works with basic setup."""
    # Arrange
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    
    # Act
    result = collision.detect(tank, [projectile])
    
    # Assert
    assert isinstance(result, list)


def test_state_management():
    """Test that state management works with basic setup."""
    # Arrange
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Act
    state.update(tank, [projectile], collision)
    
    # Assert
    assert isinstance(state.score, int)
    assert isinstance(state.game_over, bool)


def test_protocol_compliance():
    """Test that all required modules are imported and functional."""
    # This test ensures that all the modules mentioned in the design
    # can be imported and used together as expected
    
    # Import all required modules
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances to ensure they work together
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify they are all properly instantiated
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Verify basic functionality
    game.run()
    tank.move()
    tank.fire()
    projectile.move()
    projectile.interact()
    collision.detect(tank, [projectile])
    state.update(tank, [projectile], collision)