"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, following the protocol requirements.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify game components are initialized
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_grid_width')
    assert hasattr(game, '_grid_height')


def test_snake_initialization():
    """Test that the Snake class can be initialized properly."""
    snake = Snake()
    
    # Verify snake properties
    assert snake is not None
    assert hasattr(snake, '_segments')
    assert hasattr(snake, '_direction')
    
    # Verify initial position and direction
    assert snake.get_position() == (10, 10)
    assert snake._direction == (1, 0)


def test_food_initialization():
    """Test that the Food class can be initialized properly."""
    food = Food(20, 15)
    
    # Verify food properties
    assert food is not None
    assert hasattr(food, '_grid_width')
    assert hasattr(food, '_grid_height')
    assert hasattr(food, '_position')
    
    # Verify initial position is within bounds
    pos = food.get_position()
    assert 0 <= pos[0] < 20
    assert 0 <= pos[1] < 15


def test_collision_initialization():
    """Test that the Collision class can be initialized properly."""
    collision = Collision(20, 15)
    
    # Verify collision properties
    assert collision is not None
    assert hasattr(collision, '_grid_width')
    assert hasattr(collision, '_grid_height')


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake((5, 5))
    
    # Store initial position
    initial_pos = snake.get_position()
    
    # Move snake
    snake.move()
    
    # Verify snake moved correctly
    new_pos = snake.get_position()
    assert new_pos == (6, 5)  # Should move right by default


def test_snake_growth():
    """Test snake growth functionality."""
    snake = Snake((5, 5))
    
    # Store initial segments count
    initial_segments = len(snake.get_segments())
    
    # Grow snake
    snake.grow()
    
    # Verify snake grew
    new_segments = len(snake.get_segments())
    assert new_segments == initial_segments + 1


def test_food_regeneration():
    """Test food regeneration avoids snake segments."""
    snake = Snake((5, 5))
    food = Food(10, 10)
    
    # Regenerate food
    food.regenerate_food(snake.get_segments())
    
    # Verify food position is valid (not overlapping with snake)
    food_pos = food.get_position()
    snake_segments = snake.get_segments()
    
    assert food_pos not in snake_segments


def test_collision_detection():
    """Test basic collision detection."""
    # Create snake at position (5, 5)
    snake = Snake((5, 5))
    
    # Create food at same position
    food = Food(10, 10)
    food._position = (5, 5)
    
    # Create collision detector
    collision = Collision(10, 10)
    
    # Verify collision occurs
    assert collision.check_collision(snake, food) is True
    
    # Create snake at different position
    snake2 = Snake((1, 1))
    
    # Verify no collision
    assert collision.check_collision(snake2, food) is False


def test_wall_collision():
    """Test wall collision detection."""
    # Create collision detector
    collision = Collision(10, 10)
    
    # Create snake at wall position
    snake_at_wall = Snake((10, 5))  # Right wall
    
    # Verify collision detected
    assert collision.check_wall_collision(snake_at_wall) is True
    
    # Create snake away from wall
    snake_safe = Snake((5, 5))
    
    # Verify no collision
    assert collision.check_wall_collision(snake_safe) is False


def test_self_collision():
    """Test self collision detection."""
    # Create snake with overlapping segments (for testing)
    snake = Snake((5, 5))
    snake._segments = [(5, 5), (6, 5), (5, 5)]  # Head overlaps with itself
    
    # Verify collision detected
    collision = Collision(10, 10)
    assert collision.check_self_collision(snake) is True
    
    # Create snake without self collision
    snake_safe = Snake((5, 5))
    snake_safe._segments = [(5, 5), (6, 5), (7, 5)]
    
    # Verify no collision
    assert collision.check_self_collision(snake_safe) is False


def test_game_over_conditions():
    """Test game over conditions."""
    # Test wall collision
    collision = Collision(10, 10)
    snake_wall = Snake((10, 5))  # At right wall
    assert collision.check_game_over(snake_wall) is True
    
    # Test self collision
    snake_self = Snake((5, 5))
    snake_self._segments = [(5, 5), (6, 5), (5, 5)]
    assert collision.check_game_over(snake_self) is True
    
    # Test safe snake
    snake_safe = Snake((5, 5))
    assert collision.check_game_over(snake_safe) is False


def test_runtime_wiring():
    """Test basic runtime wiring of the game components."""
    # This test ensures that all imported modules work together
    try:
        # Import all required components
        from python_snake_game import Game, Snake, Food, Collision
        import pygame
        
        # Create instances
        game = Game()
        snake = Snake()
        food = Food(20, 15)
        collision = Collision(20, 15)
        
        # Verify they can be instantiated without errors
        assert isinstance(game, Game)
        assert isinstance(snake, Snake)
        assert isinstance(food, Food)
        assert isinstance(collision, Collision)
        
    except Exception as e:
        assert False, f"Runtime wiring failed: {e}"