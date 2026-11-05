"""
Protocol test for the Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the Snake Game implementation, ensuring that the protocol requirements
are met and the core functionality works as expected.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized with default parameters."""
    game = Game()
    
    # Verify game components were created
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify game state
    assert game._game_over is False
    assert game._score == 0


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at position (5, 5) moving right
    snake = Snake((5, 5), (1, 0))
    
    # Move the snake
    snake.move()
    
    # Check that snake moved correctly
    assert snake.head == (6, 5)
    assert len(snake.body) == 1  # Should still have only one segment


def test_snake_growth():
    """Test that snake grows when instructed."""
    snake = Snake((5, 5), (1, 0))
    
    # Grow the snake
    snake.grow()
    
    # Move the snake - this should now add a segment
    snake.move()
    
    # Snake should now have 2 segments
    assert len(snake.body) == 2
    assert snake.head == (6, 5)


def test_food_generation():
    """Test that food can be generated at valid positions."""
    food = Food(10, 10)
    
    # Generate food at position (0, 0) - this should work
    food.generate_food([])
    
    # Check that food was generated
    assert food.is_generated() is True
    assert food.position == (0, 0)  # Position might vary due to randomness, 
                                    # but it should be within bounds


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision(10, 10)
    
    # Test wall collision - position outside grid
    assert collision.check_wall_collision((-1, 5)) is True
    assert collision.check_wall_collision((10, 5)) is True
    assert collision.check_wall_collision((5, -1)) is True
    assert collision.check_wall_collision((5, 10)) is True
    
    # Test valid position inside grid
    assert collision.check_wall_collision((5, 5)) is False


def test_game_run_without_pygame():
    """Test that the game can be instantiated and run without pygame being active."""
    # Mock pygame to prevent actual display initialization
    with patch('pygame.init') as mock_init, \
         patch('pygame.display.set_mode') as mock_display, \
         patch('pygame.time.Clock') as mock_clock:
        
        # Set up mocks
        mock_display.return_value = MagicMock()
        mock_clock.return_value = MagicMock()
        
        # Create game instance
        game = Game()
        
        # Verify initialization
        assert game._grid_width == 20
        assert game._grid_height == 15
        assert game._cell_size == 30
        assert game._game_speed == 10
        
        # Test that we can access game components
        assert game._snake is not None
        assert game._food is not None
        assert game._collision is not None
        
        # Test snake movement
        initial_head = game._snake.head
        game._snake.move()
        assert game._snake.head != initial_head


def test_game_over_conditions():
    """Test that game over conditions are handled correctly."""
    # Test wall collision
    game = Game(10, 10, 30, (9, 5), (1, 0))  # Snake starts at edge
    game._snake.change_direction((1, 0))  # Move towards right edge
    game._update()  # Move snake
    
    # Should be game over due to wall collision
    assert game._game_over is True


def test_food_collision():
    """Test that snake can collide with food."""
    # Create game
    game = Game(10, 10, 30, (5, 5))
    
    # Generate food at snake's head position
    game._food.generate_food([])  # Generate at any free position
    
    # Move snake to food position
    game._snake.move()
    
    # Simulate food collision
    if game._collision.check_food_collision(game._snake, game._food):
        game._snake.grow()
        game._score += 1
        game._food.generate_food(game._snake.body)
    
    # Score should be incremented
    assert game._score == 1
    # Snake should grow
    assert len(game._snake.body) == 2


def test_snake_self_collision():
    """Test that snake detects collision with itself."""
    # Create a simple snake
    snake = Snake((5, 5))
    
    # Move snake twice to create overlapping positions
    snake.move()
    snake.change_direction((0, 1))
    snake.move()
    
    # Now move back to create self collision
    snake.change_direction((1, 0))
    snake.move()
    
    # Should detect self collision
    assert snake.collides_with_self() is True


def test_game_initialization_with_custom_params():
    """Test that game can be initialized with custom parameters."""
    game = Game(
        grid_width=30,
        grid_height=20,
        cell_size=20,
        initial_snake_position=(15, 10),
        initial_direction=(0, 1),
        game_speed=15
    )
    
    assert game._grid_width == 30
    assert game._grid_height == 20
    assert game._cell_size == 20
    assert game._game_speed == 15
    assert game._snake.head == (15, 10)
    assert game._snake.direction == (0, 1)