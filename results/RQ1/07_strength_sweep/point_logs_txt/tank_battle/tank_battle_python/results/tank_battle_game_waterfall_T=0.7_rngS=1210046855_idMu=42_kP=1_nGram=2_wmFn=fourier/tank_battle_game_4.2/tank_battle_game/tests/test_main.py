"""
Protocol test for the tank battle game.

This module contains the protocol-level test that verifies the basic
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
    
    This test ensures that the main Game class can be instantiated without errors
    and that all its required components are properly set up.
    """
    # Arrange & Act
    game = Game()
    
    # Assert
    assert isinstance(game, Game)
    assert isinstance(game.tank, Tank)
    assert game.projectile is None
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """
    Test that the Tank class can move correctly.
    
    This test verifies the basic movement functionality of the Tank class.
    """
    # Arrange
    tank = Tank()
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Act
    tank.move()
    
    # Assert
    assert tank.x == initial_x + 1.0 * tank.direction
    assert tank.y == initial_y + 1.0 * tank.direction


def test_projectile_creation():
    """
    Test that the Projectile class can be created with correct parameters.
    
    This test ensures that Projectiles are initialized with the correct
    starting position and direction.
    """
    # Arrange
    x, y, direction = 10.0, 20.0, 0.5
    
    # Act
    projectile = Projectile(x, y, direction)
    
    # Assert
    assert projectile.x == x
    assert projectile.y == y
    assert projectile.direction == direction
    assert projectile.speed == 2.0


def test_collision_detection():
    """
    Test that the Collision class can detect collisions between tank and projectile.
    
    This test verifies the basic collision detection logic with a simple case
    where tank and projectile are close enough to collide.
    """
    # Arrange
    tank = Tank()
    projectile = Projectile(0.0, 0.0, 0.0)
    
    # Set tank at a position that should cause collision with projectile
    tank.x = 0.5
    tank.y = 0.5
    
    # Act
    collision_detector = Collision()
    result = collision_detector.detect(tank, projectile)
    
    # Assert
    assert result is True


def test_game_state_management():
    """
    Test that the State class can manage game state correctly.
    
    This test ensures that the State class properly initializes and updates
    game state variables like score and game over status.
    """
    # Arrange
    state = State()
    
    # Act
    state.initialize()
    
    # Assert
    assert state.score == 0
    assert state.game_over is False
    
    # Act
    state.update_score()
    
    # Assert
    assert state.score == 1
    
    # Act
    state.update()
    
    # Assert
    assert state.score == 1
    assert state.game_over is False


def test_runtime_wiring():
    """
    Test that all game components are properly wired together at runtime.
    
    This test ensures that the main Game class correctly integrates all
    its sub-components and that they work together as expected.
    """
    # Arrange
    game = Game()
    
    # Act
    # We can't easily test the full run() method without a proper game loop
    # So we'll just verify the components are correctly linked
    
    # Assert
    assert game.tank is not None
    assert game.collision is not None
    assert game.state is not None
    assert game.projectile is None  # Initially no projectile