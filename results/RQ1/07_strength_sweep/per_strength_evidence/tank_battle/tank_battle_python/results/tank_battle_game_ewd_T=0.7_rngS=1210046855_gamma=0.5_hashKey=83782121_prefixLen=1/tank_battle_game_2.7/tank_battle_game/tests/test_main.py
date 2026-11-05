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
    """Test that tank movement and firing methods work as expected."""
    # Arrange
    tank = Tank(position=(0.0, 0.0), direction=0.0)
    
    # Act
    tank.move(distance=5.0)
    tank.fire()
    
    # Assert (using print statements for verification in this simple test)
    # The methods should execute without error and print messages
    # We're testing the interface here, not the exact output


def test_projectile_movement():
    """Test that projectile movement works correctly."""
    # Arrange
    projectile = Projectile(position=(1.0, 1.0), velocity=(2.0, 2.0))
    
    # Act
    projectile.move(time_delta=1.0)
    
    # Assert
    # The projectile should have moved based on its velocity
    # Note: This test relies on the print statement for verification in the current implementation


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    # Arrange
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5), velocity=(0.0, 0.0))
    collision = Collision()
    
    # Act
    collided = collision.detect(tank, [projectile])
    
    # Assert
    # With collision radius of 1.0 and positions at (0,0) and (0.5,0.5),
    # they should collide since distance is sqrt(0.5^2 + 0.5^2) = ~0.707 < 1.0
    assert len(collided) == 1


def test_game_state_update():
    """Test that game state updates correctly."""
    # Arrange
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5), velocity=(0.0, 0.0))
    collision = Collision()
    state = State()
    
    # Act
    state.update(tank, [projectile], collision)
    game_state = state.get_state()
    
    # Assert
    # The state should have updated health due to collision
    # and the projectile should be deactivated
    assert game_state['health'] == 90  # 100 - 10
    assert game_state['score'] == 10   # 1 projectile * 10
    assert game_state['round'] == 2   # incremented from 1
    assert not projectile.active      # projectile should be deactivated


def test_game_components_are_properly_connected():
    """Test that all game components are properly wired together."""
    # Arrange
    game = Game()
    
    # Act
    # Call methods that connect different components
    game.tank.move()
    game.tank.fire()
    game.projectile.move()
    game.projectile.interact()
    game.collision.detect(game.tank, [game.projectile])
    game.state.update(game.tank, [game.projectile], game.collision)
    
    # Assert
    # All these operations should complete without raising exceptions
    # and the state should reflect the changes
    state_data = game.state.get_state()
    assert state_data['round'] == 2  # Should have incremented after one cycle