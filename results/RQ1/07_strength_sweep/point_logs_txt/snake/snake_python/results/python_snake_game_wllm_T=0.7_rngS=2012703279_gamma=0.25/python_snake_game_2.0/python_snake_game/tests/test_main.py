"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the protocol.
"""

import sys
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main components can be imported and instantiated."""
    # Test importing and creating instances
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test instantiation of core components
    game = Game()
    snake = Snake()
    food = Food(20, 15)
    collision = Collision()
    
    # Verify basic properties
    assert game.score == 0
    assert not game.game_over
    assert len(snake.segments) == 3
    assert food.position is not None


def test_core_rule_snake_movement():
    """Test the basic snake movement functionality."""
    # Create a snake with known initial position
    initial_segments = [(5, 10), (4, 10), (3, 10)]
    snake = Snake(initial_segments)
    
    # Verify initial state
    assert snake.segments == initial_segments
    assert snake.head == (5, 10)
    
    # Move snake right
    snake.move((1, 0))
    
    # Verify new head position and tail removal
    expected_segments = [(6, 10), (5, 10), (4, 10)]
    assert snake.segments == expected_segments
    assert snake.head == (6, 10)


def test_core_rule_food_generation():
    """Test the basic food generation functionality."""
    # Create food with specific grid size
    food = Food(10, 10)
    
    # Verify initial position is within grid bounds
    pos = food.position
    assert 0 <= pos[0] < 10
    assert 0 <= pos[1] < 10
    
    # Generate new food and verify it's different
    old_pos = food.position
    food.generate_food()
    new_pos = food.position
    
    # Should have a new position (very unlikely to be the same)
    assert new_pos != old_pos


def test_core_rule_collision_detection():
    """Test basic collision detection logic."""
    # Test wall collision
    assert Collision.check_wall_collision((0, 0), 10, 10) is False
    assert Collision.check_wall_collision((-1, 5), 10, 10) is True
    assert Collision.check_wall_collision((10, 5), 10, 10) is True
    assert Collision.check_wall_collision((5, -1), 10, 10) is True
    assert Collision.check_wall_collision((5, 10), 10, 10) is True
    
    # Test snake collision (head with body)
    segments = [(5, 5), (4, 5), (3, 5)]
    assert Collision.check_snake_collision((5, 5), segments) is True
    assert Collision.check_snake_collision((4, 5), segments) is True
    assert Collision.check_snake_collision((3, 5), segments) is True
    assert Collision.check_snake_collision((6, 5), segments) is False
    
    # Test food collision
    assert Collision.check_food_collision((5, 5), (5, 5)) is True
    assert Collision.check_food_collision((5, 5), (6, 5)) is False


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game()
    
    # Check that game components are properly initialized
    assert game.score == 0
    assert not game.game_over
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)


def test_game_update_state():
    """Test basic game state update functionality."""
    game = Game()
    
    # Store initial state
    initial_score = game.score
    initial_game_over = game.game_over
    
    # Call update (this simulates one game step)
    game._update_game_state()
    
    # Basic assertions - we don't expect changes in this simple test
    assert game.score == initial_score
    assert game.game_over == initial_game_over


def test_game_reset():
    """Test game reset functionality."""
    game = Game()
    
    # Modify game state
    game._score = 100
    game._game_over = True
    
    # Reset the game
    game.reset()
    
    # Verify reset conditions
    assert game.score == 0
    assert not game.game_over
    assert game._snake.segments == [(5, 10), (4, 10), (3, 10)]
    assert game._food.position is not None


def test_main_function_runs_without_error():
    """Test that the main function runs without raising exceptions."""
    # Mock pygame initialization to avoid actual display setup
    with patch('pygame.init'):
        try:
            # Import main after mocking to ensure clean state
            from Main import main
            
            # Capture output
            with patch('sys.stdout') as mock_stdout:
                result = main()
                
            # Verify result
            assert result == "Game completed successfully"
            
        except Exception as e:
            # If there's an exception, fail the test
            raise AssertionError(f"Main function failed with exception: {e}")