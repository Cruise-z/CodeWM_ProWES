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


def test_tank_movement_and_firing():
    """
    Test basic tank movement and firing functionality.
    
    This test verifies that the Tank class can perform movement and firing actions
    without throwing exceptions, ensuring core domain logic works as expected.
    """
    # Create a new tank instance
    tank = Tank()
    
    # These methods should not raise exceptions
    tank.move()
    tank.fire()


def test_projectile_movement_and_interaction():
    """
    Test basic projectile movement and interaction functionality.
    
    This test verifies that the Projectile class can perform movement and interaction
    actions without throwing exceptions, ensuring core domain logic works as expected.
    """
    # Create a new projectile instance
    projectile = Projectile()
    
    # These methods should not raise exceptions
    projectile.move()
    projectile.interact()


def test_collision_detection():
    """
    Test basic collision detection functionality.
    
    This test verifies that the Collision class can perform collision detection
    without throwing exceptions, ensuring core rule logic works as expected.
    """
    # Create a new collision detector instance
    collision = Collision()
    
    # The detect method should not raise exceptions
    result = collision.detect()
    assert isinstance(result, bool)


def test_game_state_management():
    """
    Test basic game state management functionality.
    
    This test verifies that the State class can update game state
    without throwing exceptions, ensuring core rule logic works as expected.
    """
    # Create a new state manager instance
    state = State()
    
    # The update method should not raise exceptions
    state.update()
    
    # Verify that state variables are properly initialized
    assert isinstance(state.score, int)
    assert isinstance(state.round_number, int)
    assert isinstance(state.game_over, bool)
    assert isinstance(state.winner, str)


def test_runtime_wiring():
    """
    Test basic runtime wiring between components.
    
    This test ensures that all components can be imported and instantiated
    correctly, verifying the basic runtime setup works as expected.
    """
    # Import all required modules
    from tank_battle_game.game import Game
    from tank_battle_game.tank import Tank
    from tank_battle_game.projectile import Projectile
    from tank_battle_game.collision import Collision
    from tank_battle_game.state import State
    
    # Create instances of all components
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify all instances are created correctly
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)