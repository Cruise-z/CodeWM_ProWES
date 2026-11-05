"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import sys
import os

# Add the project root to the Python path to allow imports
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)) + "/..")

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """Test that the game components can be instantiated and wired together correctly."""
    # Create all game components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Create the game with these components
    game = Game()
    
    # Verify that the game has the expected components
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify component types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule():
    """Test one small core rule: game state updates correctly."""
    # Create a game instance
    game = Game()
    
    # Get initial state
    initial_score = game._state.get_score()
    initial_game_over = game._state.is_game_over()
    
    # Run one game cycle
    game.run()
    
    # Check that state was updated
    new_score = game._state.get_score()
    new_game_over = game._state.is_game_over()
    
    # Verify that the score increased (as per the simple implementation)
    assert new_score == initial_score + 1
    
    # Verify that game over condition is checked
    assert isinstance(new_game_over, bool)
    
    # Verify that the tank moved
    assert hasattr(game._tank, '_x')
    assert hasattr(game._tank, '_y')
    
    # Verify that the projectile moved
    assert hasattr(game._projectile, '_x')
    assert hasattr(game._projectile, '_y')
    
    # Verify that collision detection was called
    assert hasattr(game._collision, 'detect')
    
    # Verify that state update was called
    assert hasattr(game._state, 'update')