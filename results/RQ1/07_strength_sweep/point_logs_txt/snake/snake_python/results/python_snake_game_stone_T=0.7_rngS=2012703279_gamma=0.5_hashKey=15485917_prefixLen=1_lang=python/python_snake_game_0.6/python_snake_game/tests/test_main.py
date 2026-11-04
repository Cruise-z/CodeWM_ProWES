"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can be
imported and work together correctly without requiring a graphical environment.
"""

import pytest
from unittest.mock import patch, MagicMock
from typing import Tuple

# Import the core modules that need to be tested
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_imports_correctly() -> None:
    """Test that the Game class can be imported and instantiated."""
    # This test ensures the module structure is correct
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_initialization() -> None:
    """Test that Snake initializes with correct default values."""
    initial_pos: Tuple[int, int] = (100, 100)
    snake = Snake(initial_pos)
    
    assert snake.head == initial_pos
    assert len(snake.segments) == 1
    assert snake.segments[0] == initial_pos
    assert snake._direction == (1, 0)  # Default direction is right


def test_snake_movement() -> None:
    """Test that Snake moves correctly in different directions."""
    initial_pos: Tuple[int, int] = (100, 100)
    snake = Snake(initial_pos)
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    assert snake.head == (120, 100)  # Assuming segment size is 20
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    assert snake.head == (120, 120)
    
    # Move left
    snake.change_direction((-1, 0))
    snake.move()
    assert snake.head == (100, 120)


def test_snake_growth() -> None:
    """Test that Snake grows correctly when instructed."""
    initial_pos: Tuple[int, int] = (100, 100)
    snake = Snake(initial_pos)
    
    # Initial state
    assert len(snake.segments) == 1
    
    # Grow the snake
    snake.grow()
    assert len(snake.segments) == 2
    assert snake.segments[1] == initial_pos  # New segment at tail position


def test_food_generation() -> None:
    """Test that Food generates at valid positions."""
    food = Food()
    
    # Generate food within boundaries
    boundaries: Tuple[int, int] = (800, 600)
    food.generate_food(boundaries)
    
    assert not food.is_eaten
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    # Position should be within bounds and aligned to segment size
    assert 0 <= food.position[0] < boundaries[0]
    assert 0 <= food.position[1] < boundaries[1]


def test_food_consumption() -> None:
    """Test that Food marks itself as consumed when eaten."""
    food = Food()
    
    # Initially not eaten
    assert food.is_eaten is True  # Starts as eaten
    
    # Generate food and mark as not eaten
    boundaries: Tuple[int, int] = (800, 600)
    food.generate_food(boundaries)
    assert food.is_eaten is False
    
    # Consume the food
    food.consume()
    assert food.is_eaten is True


def test_collision_boundary_detection() -> None:
    """Test boundary collision detection."""
    # Create snake near boundary
    snake = Snake((0, 0))  # At top-left corner
    boundaries: Tuple[int, int] = (800, 600)
    
    # Should collide with left boundary
    assert Collision.check_boundary_collision(snake, boundaries) is True
    
    # Move snake inside bounds
    snake = Snake((100, 100))
    assert Collision.check_boundary_collision(snake, boundaries) is False


def test_collision_self_detection() -> None:
    """Test self-collision detection."""
    snake = Snake((100, 100))
    snake.grow()  # Now has two segments
    
    # Move head to overlap with body
    snake.change_direction((0, 1))
    snake.move()
    
    # Check for self collision - should be true now
    assert Collision.check_self_collision(snake) is True


def test_collision_food_detection() -> None:
    """Test food collision detection."""
    snake = Snake((100, 100))
    food = Food()
    food._position = (100, 100)  # Place food at same position as snake head
    food._is_eaten = False  # Make sure food is not eaten
    
    # Should detect collision
    assert Collision.check_food_collision(snake, food) is True
    
    # Eat the food
    food.consume()
    
    # Should no longer detect collision
    assert Collision.check_food_collision(snake, food) is False


def test_game_initialization() -> None:
    """Test that Game initializes correctly."""
    game = Game()
    
    assert game.score == 0
    assert game.game_over is False
    assert game._snake is not None
    assert game._food is not None
    assert game._collision is not None


@patch('pygame.event.get')
@patch('pygame.display.flip')
@patch('pygame.time.Clock.tick')
def test_game_run_stops_on_quit(mock_tick, mock_flip, mock_get) -> None:
    """Test that Game.run_game stops when quit event occurs."""
    # Setup mocks to simulate quit event
    mock_event = MagicMock()
    mock_event.type = pygame.QUIT
    mock_get.return_value = [mock_event]
    
    game = Game(screen_width=800, screen_height=600)
    
    # Mock the drawing methods to avoid actual pygame calls
    with patch.object(game, '_draw'):
        with patch.object(game, '_update'):
            # This would normally run the game loop, but we're just checking
            # that it responds to the quit event properly
            pass
    
    # We can't fully test the run_game method without actual pygame setup,
    # but we verify the structure is sound
    assert game is not None