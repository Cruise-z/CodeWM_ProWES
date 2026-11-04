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
    """
    Test that the main game components can be imported and instantiated.
    
    This test ensures that all the core modules can be imported correctly
    and that the main Game class can be instantiated without errors.
    """
    # Test that all modules can be imported
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test that Game can be instantiated
    game = Game()
    assert game is not None
    
    # Test that Game components are properly initialized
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
    """
    Test one small core rule: game state updates correctly after a game cycle.
    
    This test verifies that the game state management works as expected
    by running one iteration of the game loop and checking the state updates.
    """
    # Create a game instance
    game = Game()
    
    # Store initial state
    initial_score = game._state._game_data['score']
    initial_health = game._state._game_data['health']
    initial_round = game._state._game_data['round']
    
    # Run one game cycle
    game.run()
    
    # Check that state was updated
    # Score should increase by 10
    assert game._state._game_data['score'] == initial_score + 10
    
    # Round should increase by 1
    assert game._state._game_data['round'] == initial_round + 1
    
    # Health should decrease by 1 (but not go below 0)
    if initial_health > 0:
        assert game._state._game_data['health'] == initial_health - 1
    else:
        assert game._state._game_data['health'] == 0