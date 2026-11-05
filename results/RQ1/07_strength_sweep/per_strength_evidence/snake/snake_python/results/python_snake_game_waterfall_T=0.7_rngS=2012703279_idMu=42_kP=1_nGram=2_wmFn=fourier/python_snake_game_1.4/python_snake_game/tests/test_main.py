"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It tests the integration between the main components without requiring a graphical interface.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 20
    assert game.grid_height == 15
    assert game.segment_size == 20
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.running is False
    assert game.score == 0


def test_snake_initialization():
    """Test that the Snake object initializes correctly."""
    snake = Snake()
    
    assert snake.segment_size == 20
    assert snake.direction == (1, 0)  # Default direction
    assert len(snake.segments) == 1
    assert snake.segments[0] == (100, 100)  # Default initial position


def test_food_initialization():
    """Test that the Food object initializes correctly."""
    food = Food()
    
    assert food.grid_width == 20
    assert food.grid_height == 20
    assert food.segment_size == 20
    # Position should be set during initialization
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_initialization():
    """Test that the Collision object initializes correctly."""
    collision = Collision()
    
    assert collision.grid_width == 20
    assert collision.grid_height == 20
    assert collision.segment_size == 20


def test_snake_movement():
    """Test that the Snake moves correctly."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Store initial position
    initial_position = snake.get_head_position()
    
    # Move the snake
    snake.move()
    
    # Check that head moved one segment size to the right
    new_position = snake.get_head_position()
    assert new_position == (initial_position[0] + snake.segment_size, initial_position[1])


def test_snake_growth():
    """Test that the Snake grows correctly."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Store initial segments count
    initial_segments = len(snake.get_segments())
    
    # Grow the snake
    snake.grow()
    
    # Check that segments count increased by 1
    new_segments = len(snake.get_segments())
    assert new_segments == initial_segments + 1
    
    # Check that new segment is at the tail position
    tail_position = snake.get_segments()[-1]
    assert tail_position == (100, 100)


def test_food_generation():
    """Test that Food generates a new position."""
    food = Food(grid_width=10, grid_height=10, segment_size=20)
    
    # Store initial position
    initial_position = food.get_position()
    
    # Generate new food position
    food.generate_food()
    
    # Check that position changed
    new_position = food.get_position()
    assert new_position != initial_position


def test_collision_detection_with_self():
    """Test that Collision detects self-collision."""
    # Create a snake that will collide with itself
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    # Make it grow so we have a body
    snake.grow()
    # Move it back to the head position to create self-collision
    snake.change_direction((0, 1))
    snake.move()
    snake.move()
    
    # Create collision handler
    collision = Collision(grid_width=20, grid_height=15, segment_size=20)
    
    # Create food (not relevant for this test)
    food = Food()
    
    # Check collision result
    result = collision.check_collision(snake, food)
    assert result == "self"


def test_collision_boundary():
    """Test that Collision detects boundary collision."""
    # Create a snake positioned at the boundary
    snake = Snake(initial_position=(0, 0), initial_direction=(-1, 0))
    # Move it to hit the left boundary
    snake.move()
    
    # Create collision handler
    collision = Collision(grid_width=20, grid_height=15, segment_size=20)
    
    # Create food (not relevant for this test)
    food = Food()
    
    # Check collision result
    result = collision.check_collision(snake, food)
    assert result == "boundary"


def test_collision_food():
    """Test that Collision detects food collision."""
    # Create a snake at the same position as food
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    food = Food(segment_size=20)
    # Set food position to match snake head
    food.position = (100, 100)
    
    # Create collision handler
    collision = Collision(grid_width=20, grid_height=15, segment_size=20)
    
    # Check collision result
    result = collision.check_collision(snake, food)
    assert result == "food"


def test_game_over_conditions():
    """Test that game properly detects game over conditions."""
    # Test self collision
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    snake.grow()
    snake.change_direction((0, 1))
    snake.move()
    snake.move()
    
    food = Food()
    collision = Collision()
    
    # Create a mock game to test update_game_state
    with patch('python_snake_game.game.pygame') as mock_pygame:
        mock_pygame.event.get.return_value = []
        game = Game()
        game.snake = snake
        game.food = food
        game.collision = collision
        
        # Mock the clock.tick method to avoid delays
        game.clock = MagicMock()
        
        result = game.update_game_state()
        assert result == "game_over"


def test_basic_runtime_wiring():
    """Test basic runtime wiring by ensuring imports work correctly."""
    # These imports should not raise ImportError
    from python_snake_game.game import Game
    from python_snake_game.snake import Snake
    from python_snake_game.food import Food
    from python_snake_game.collision import Collision
    
    # Test that we can instantiate these classes
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify basic functionality
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)