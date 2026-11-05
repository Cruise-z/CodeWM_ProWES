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
    """
    Test that the Game class can be initialized correctly.
    
    This test verifies that all required components are properly instantiated
    when creating a new Game instance.
    """
    # Create a new game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_game_run_returns_string():
    """
    Test that the Game.run() method returns a string.
    
    This test ensures that the core game loop method returns the expected type
    as defined in the design specification.
    """
    # Create a new game instance
    game = Game()
    
    # Call the run method and verify return type
    result = game.run()
    assert isinstance(result, str)


def test_tank_movement():
    """
    Test that the Tank class can perform movement.
    
    This test verifies the basic functionality of the tank's movement method
    as part of the core domain logic.
    """
    # Create a new tank instance
    tank = Tank()
    
    # Call the move method (should not raise an exception)
    tank.move()
    
    # Verify tank properties are still accessible
    assert hasattr(tank, 'position_x')
    assert hasattr(tank, 'position_y')
    assert hasattr(tank, 'direction')
    assert hasattr(tank, 'health')


def test_projectile_movement():
    """
    Test that the Projectile class can perform movement.
    
    This test verifies the basic functionality of the projectile's movement method
    as part of the core domain logic.
    """
    # Create a new projectile instance
    projectile = Projectile()
    
    # Call the move method (should not raise an exception)
    projectile.move()
    
    # Verify projectile properties are still accessible
    assert hasattr(projectile, 'position_x')
    assert hasattr(projectile, 'position_y')
    assert hasattr(projectile, 'velocity_x')
    assert hasattr(projectile, 'velocity_y')
    assert hasattr(projectile, 'active')


def test_collision_detection():
    """
    Test that the Collision class can perform collision detection.
    
    This test verifies the basic functionality of the collision detection method
    as part of the core rule logic.
    """
    # Create a new collision instance
    collision = Collision()
    
    # Call the detect method and verify return type
    result = collision.detect()
    assert isinstance(result, bool)


def test_state_update():
    """
    Test that the State class can update game state.
    
    This test verifies the basic functionality of the state update method
    as part of the core rule logic.
    """
    # Create a new state instance
    state = State()
    
    # Call the update method (should not raise an exception)
    state.update()
    
    # Verify state properties are still accessible
    assert hasattr(state, 'score')
    assert hasattr(state, 'round_number')
    assert hasattr(state, 'game_over')
    assert hasattr(state, 'winner')