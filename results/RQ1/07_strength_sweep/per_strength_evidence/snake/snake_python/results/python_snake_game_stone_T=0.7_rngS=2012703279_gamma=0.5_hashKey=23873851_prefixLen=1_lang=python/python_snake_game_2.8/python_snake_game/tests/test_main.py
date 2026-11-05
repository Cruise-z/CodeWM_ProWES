"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the main components
can be imported and work together correctly without UI dependencies.
"""

import sys
from unittest.mock import patch, MagicMock
import pytest

# Test imports - these should be the same modules used in Main.py
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_imports_work_correctly():
    """Test that all required modules can be imported successfully."""
    # This test ensures the imports in the __init__.py work as expected
    from python_snake_game import Game as ImportedGame
    from python_snake_game import Snake as ImportedSnake
    from python_snake_game import Food as ImportedFood
    from python_snake_game import Collision as ImportedCollision
    
    assert ImportedGame is Game
    assert ImportedSnake is Snake
    assert ImportedFood is Food
    assert ImportedCollision is Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    assert game.score == 0
    assert game.game_over is False
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20


def test_snake_initialization():
    """Test that the Snake class can be initialized properly."""
    snake = Snake()
    
    assert len(snake.get_segments()) == 1
    assert snake.head == (100, 100)
    assert snake.direction == (1, 0)  # Right direction by default


def test_food_initialization():
    """Test that the Food class can be initialized properly."""
    food = Food()
    
    assert food.position is not None
    assert food.grid_width == 20
    assert food.grid_height == 20
    assert food.segment_size == 20


def test_collision_initialization():
    """Test that the Collision class can be initialized properly."""
    collision = Collision()
    
    assert collision.screen_width == 800
    assert collision.screen_height == 600
    assert collision.segment_size == 20


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake(initial_position=(100, 100))
    
    # Store initial head position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Head should have moved one segment size in current direction (right)
    expected_new_head = (initial_head[0] + snake.segment_size, initial_head[1])
    assert snake.head == expected_new_head
    
    # Body should have one less segment (tail removed)
    assert len(snake.body) == 0


def test_snake_growth():
    """Test snake growth functionality."""
    snake = Snake(initial_position=(100, 100))
    
    # Store initial segments
    initial_segments = snake.get_segments()
    
    # Grow the snake
    snake.grow()
    
    # Should have one more segment (at tail position)
    assert len(snake.get_segments()) == len(initial_segments) + 1
    assert snake.get_segments()[-1] == initial_segments[-1]


def test_food_generation():
    """Test food generation logic."""
    snake = Snake(initial_position=(100, 100))
    food = Food()
    
    # Generate food avoiding snake segments
    snake_segments = snake.get_segments()
    food.generate_food(snake_segments)
    
    # Food position should not overlap with snake segments
    assert food.get_position() not in snake_segments


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    snake = Snake(initial_position=(100, 100))
    
    # Test wall collision - head outside bounds
    wall_collision = collision.check_wall_collision((-10, 100))
    assert wall_collision is True
    
    # Test wall collision - head inside bounds
    no_wall_collision = collision.check_wall_collision((100, 100))
    assert no_wall_collision is False
    
    # Test self collision - head at body position
    snake.move()  # Move snake so head is at (120, 100)
    head_position = snake.head
    body_segments = snake.body
    
    # No self collision initially since body is empty
    no_self_collision = collision.check_self_collision(head_position, body_segments)
    assert no_self_collision is False
    
    # Test food collision - head at food position
    food_pos = (100, 100)
    food_collision = collision.check_food_collision(head_position, food_pos)
    assert food_collision is False  # Head is at (120, 100), food is at (100, 100)


def test_game_state_update():
    """Test the game state update logic with minimal mocking."""
    # Create a mock snake and food to avoid pygame dependency
    game = Game()
    
    # Mock the snake to avoid complex movement in test
    with patch.object(game.snake, 'move') as mock_move:
        with patch.object(game.snake, 'head', (100, 100)):
            with patch.object(game.snake, 'body', []):
                with patch.object(game.collision, 'check_wall_collision', return_value=False):
                    with patch.object(game.collision, 'check_self_collision', return_value=False):
                        with patch.object(game.collision, 'check_food_collision', return_value=False):
                            # Call update game state
                            game._update_game_state()
                            
                            # Verify snake move was called
                            mock_move.assert_called_once()


def test_game_over_condition():
    """Test that game over condition is set correctly."""
    game = Game()
    
    # Mock collision detection to simulate wall collision
    with patch.object(game.collision, 'check_wall_collision', return_value=True):
        with patch.object(game.snake, 'head', (100, 100)):
            with patch.object(game.snake, 'body', []):
                game._update_game_state()
                
                # Game should be over
                assert game.game_over is True


def test_score_increase():
    """Test that score increases when food is eaten."""
    game = Game()
    
    # Mock collision detection to simulate food collision
    with patch.object(game.collision, 'check_food_collision', return_value=True):
        with patch.object(game.snake, 'head', (100, 100)):
            with patch.object(game.snake, 'body', []):
                with patch.object(game.snake, 'get_segments', return_value=[(100, 100)]):
                    with patch.object(game.food, 'generate_food'):
                        # Call update game state
                        game._update_game_state()
                        
                        # Score should increase
                        assert game.score == 1
                        
                        # Snake should grow
                        assert len(game.snake.get_segments()) == 2