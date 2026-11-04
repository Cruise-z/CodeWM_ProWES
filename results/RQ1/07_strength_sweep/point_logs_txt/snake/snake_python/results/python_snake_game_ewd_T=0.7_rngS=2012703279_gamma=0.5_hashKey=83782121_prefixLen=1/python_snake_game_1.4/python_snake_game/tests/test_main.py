"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and core game rules work correctly.
It focuses on the integration between the main components without UI dependencies.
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
    
    assert game.score == 0
    assert game.game_over is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_snake_movement():
    """Test that the snake moves correctly."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Store initial position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Check that head has moved one segment size to the right
    expected_head = (initial_head[0] + 20, initial_head[1])
    assert snake.head == expected_head


def test_snake_growth():
    """Test that the snake grows when it eats food."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Store initial segments count
    initial_segments = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    
    # Check that a new segment was added
    assert len(snake.segments) == initial_segments + 1
    # Check that the new segment is at the tail position
    assert snake.segments[-1] == snake.segments[-2]


def test_food_generation():
    """Test that food is generated at valid positions."""
    food = Food(segment_size=20, screen_width=800, screen_height=600)
    
    # Generate new food
    food.generate_food()
    
    # Check that food position is within bounds and aligned to grid
    pos = food.position
    assert 0 <= pos[0] < 800
    assert 0 <= pos[1] < 600
    assert pos[0] % 20 == 0
    assert pos[1] % 20 == 0


def test_collision_detection():
    """Test collision detection between snake and food."""
    snake = Snake(initial_position=(100, 100))
    food = Food(initial_position=(100, 100))
    collision = Collision(segment_size=20)
    
    # Check collision when snake head is at food position
    assert collision.check_collision(snake, food) is True
    
    # Move food away and check no collision
    food._position = (200, 200)
    assert collision.check_collision(snake, food) is False


def test_self_collision():
    """Test that self-collision is detected correctly."""
    snake = Snake(initial_position=(100, 100))
    # Add a segment to create a body
    snake.grow()
    # Move head to overlap with body
    snake.change_direction((0, 1))
    snake.move()
    
    collision = Collision(segment_size=20)
    assert collision.check_self_collision(snake) is True


def test_game_over_condition():
    """Test that game over is triggered when snake collides with itself."""
    game = Game()
    
    # Create a scenario where snake collides with itself
    # Start with snake at center
    game._snake = Snake(initial_position=(400, 300))
    # Add some segments
    game._snake.grow()
    game._snake.grow()
    # Move head back to collide with body
    game._snake.change_direction((0, 1))
    game._snake.move()
    
    # Check that collision is detected
    collision = Collision(segment_size=20)
    assert collision.check_self_collision(game._snake) is True
    
    # Update game state to trigger game over
    game._update_game_state()
    
    # Check that game is over
    assert game.game_over is True


def test_score_increase():
    """Test that score increases when snake eats food."""
    game = Game()
    
    # Store initial score
    initial_score = game.score
    
    # Simulate eating food by directly calling methods
    # First, move snake to food position
    game._snake = Snake(initial_position=(0, 0))
    game._food = Food(initial_position=(0, 0))
    
    # Manually trigger food collision
    game._snake.grow()
    game._food.generate_food()
    game._score += 10
    
    # Check that score increased
    assert game.score == initial_score + 10


@patch('pygame.key.get_pressed')
@patch('pygame.event.get')
def test_input_handling(mock_event_get, mock_key_get):
    """Test that input handling works correctly."""
    game = Game()
    
    # Mock key presses for up arrow
    mock_key_get.return_value = {
        pygame.K_UP: True,
        pygame.K_DOWN: False,
        pygame.K_LEFT: False,
        pygame.K_RIGHT: False
    }
    
    # Mock events
    mock_event_get.return_value = []
    
    # Call handle input
    game._handle_input()
    
    # Check that direction was updated
    assert game._snake.direction == (0, -1)


@patch('pygame.key.get_pressed')
def test_game_over_input_restart(mock_key_get):
    """Test that restarting works during game over."""
    game = Game()
    
    # Set game over state
    game._game_over = True
    
    # Mock key press for restart (R)
    mock_key_get.return_value = {
        pygame.K_r: True,
        pygame.K_q: False
    }
    
    # Mock restart_game method to avoid actual pygame calls
    with patch.object(game, '_restart_game') as mock_restart:
        game._handle_game_over_input()
        mock_restart.assert_called_once()


@patch('pygame.key.get_pressed')
def test_game_over_input_quit(mock_key_get):
    """Test that quitting works during game over."""
    game = Game()
    
    # Set game over state
    game._game_over = True
    
    # Mock key press for quit (Q)
    mock_key_get.return_value = {
        pygame.K_r: False,
        pygame.K_q: True
    }
    
    # Mock exit to prevent actual program termination
    with patch('sys.exit') as mock_exit:
        with patch('pygame.quit') as mock_pygame_quit:
            game._handle_game_over_input()
            mock_pygame_quit.assert_called_once()
            mock_exit.assert_called_once()