"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as required by the protocol.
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
    assert isinstance(game, Game)


def test_game_components_exist():
    """Test that all required components are properly initialized in the Game class."""
    game = Game()
    
    # Check that all required components are present
    assert hasattr(game, '_tank')
    assert isinstance(game._tank, Tank)
    
    assert hasattr(game, '_projectile')
    assert isinstance(game._projectile, Projectile)
    
    assert hasattr(game, '_collision')
    assert isinstance(game._collision, Collision)
    
    assert hasattr(game, '_state')
    assert isinstance(game._state, State)


def test_collision_detection_basic():
    """Test the basic functionality of collision detection."""
    # Create a collision detector
    collision_detector = Collision()
    
    # Create a tank at position (0, 0)
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile at the same position
    projectile = Projectile(position=(0.0, 0.0))
    
    # Test collision detection
    collisions = collision_detector.detect(tank, [projectile])
    
    # Should detect collision since both objects are at the same position
    assert len(collisions) == 1
    assert collisions[0] is True


def test_state_management():
    """Test basic state management functionality."""
    state_manager = State()
    
    # Check initial state
    initial_state = state_manager.get_state()
    assert initial_state['score'] == 0
    assert initial_state['round'] == 1
    assert initial_state['is_game_over'] is False
    assert initial_state['winner'] is None
    
    # Test incrementing score
    state_manager.increment_score(10)
    updated_state = state_manager.get_state()
    assert updated_state['score'] == 10
    
    # Test advancing to next round
    state_manager.next_round()
    updated_state = state_manager.get_state()
    assert updated_state['round'] == 2
    
    # Test ending game
    state_manager.end_game("Player1")
    final_state = state_manager.get_state()
    assert final_state['is_game_over'] is True
    assert final_state['winner'] == "Player1"


def test_runtime_wiring():
    """Test that the main runtime wiring works correctly."""
    # This test ensures that all components can be imported and instantiated
    # as expected by the runtime entry point Main.py
    
    # Import and instantiate all components
    game = Game()
    
    # Verify all components are accessible
    assert game._tank is not None
    assert game._projectile is not None
    assert game._collision is not None
    assert game._state is not None
    
    # Verify they are the correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)