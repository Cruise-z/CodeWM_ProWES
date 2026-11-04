"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized with default values."""
    game = Game()
    
    assert game is not None
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert game._cell_size == 30
    assert game._game_over is False
    assert game._score == 0


def test_snake_initialization():
    """Test that the Snake class can be initialized with default values."""
    initial_pos = (10, 7)
    initial_dir = (1, 0)
    snake = Snake(initial_pos, initial_dir)
    
    assert snake is not None
    assert snake.get_head() == initial_pos
    assert snake.get_direction() == initial_dir
    assert len(snake.get_body()) == 1


def test_food_initialization():
    """Test that the Food class can be initialized with default values."""
    grid_width = 20
    grid_height = 15
    food = Food(grid_width, grid_height)
    
    assert food is not None
    assert food._grid_width == grid_width
    assert food._grid_height == grid_height
    assert isinstance(food.get_position(), tuple)


def test_collision_initialization():
    """Test that the Collision class can be instantiated."""
    collision = Collision()
    
    assert collision is not None


def test_snake_movement():
    """Test that the Snake can move in the correct direction."""
    initial_pos = (10, 7)
    initial_dir = (1, 0)
    snake = Snake(initial_pos, initial_dir)
    
    # Store initial head position
    initial_head = snake.get_head()
    
    # Move the snake
    snake.move()
    
    # Head should have moved one step in the direction
    expected_head = (initial_head[0] + initial_dir[0], 
                     initial_head[1] + initial_dir[1])
    
    assert snake.get_head() == expected_head


def test_snake_growth():
    """Test that the Snake grows when instructed."""
    initial_pos = (10, 7)
    snake = Snake(initial_pos)
    
    # Get initial body length
    initial_length = len(snake.get_body())
    
    # Grow the snake
    snake.grow()
    
    # Move to update body
    snake.move()
    
    # Body should have grown by one
    assert len(snake.get_body()) == initial_length + 1


def test_food_generation():
    """Test that Food generates a new position."""
    grid_width = 20
    grid_height = 15
    food = Food(grid_width, grid_height)
    
    # Get initial position
    initial_pos = food.get_position()
    
    # Generate new food
    food.generate_food()
    
    # Position should be different (very likely)
    new_pos = food.get_position()
    
    # Just check that it's still within bounds
    assert 0 <= new_pos[0] < grid_width
    assert 0 <= new_pos[1] < grid_height


def test_collision_detection_wall():
    """Test that collision detection works for wall collisions."""
    # Create a snake positioned at the edge
    snake = Snake((0, 7))  # At left edge
    food = Food(20, 15)
    
    # Move snake left to cause wall collision
    snake.change_direction((-1, 0))
    snake.move()
    
    # Check collision results
    result = Collision.check_collision(snake, food, 20, 15)
    
    assert result["wall_collision"] is True
    assert result["head_collision"] is False
    assert result["food_collision"] is False


def test_collision_detection_food():
    """Test that collision detection works for food collisions."""
    # Create snake and food at same position
    snake = Snake((10, 7))
    food = Food(20, 15)
    food._position = (10, 7)  # Put food where snake is
    
    # Check collision results
    result = Collision.check_collision(snake, food, 20, 15)
    
    assert result["wall_collision"] is False
    assert result["head_collision"] is False
    assert result["food_collision"] is True


def test_game_over_condition():
    """Test that game over is properly detected."""
    # Create snake at edge to cause wall collision
    snake = Snake((0, 7))
    food = Food(20, 15)
    
    # Move snake left to cause wall collision
    snake.change_direction((-1, 0))
    snake.move()
    
    # Check if game over condition is met
    game_over = Collision.check_game_over(snake, food, 20, 15)
    
    assert game_over is True


def test_reset_game():
    """Test that the game can be reset to initial state."""
    game = Game()
    
    # Modify some game state
    game._score = 10
    game._game_over = True
    
    # Reset the game
    game.reset_game()
    
    assert game._score == 0
    assert game._game_over is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
@patch('pygame.event.get')
@patch('pygame.quit')
def test_game_run(mock_quit, mock_event_get, mock_clock, mock_display, mock_init):
    """Test that the game run method doesn't crash with mocked pygame calls."""
    # Mock pygame functions to avoid actual graphics
    mock_display.return_value = MagicMock()
    mock_event_get.return_value = [
        MagicMock(type=pygame.QUIT)
    ]
    mock_clock.return_value.tick = MagicMock()
    
    game = Game()
    
    # Should not raise any exceptions
    with patch.object(game, '_update_state') as mock_update, \
         patch.object(game, '_render') as mock_render:
        
        # Run the game briefly
        game.run_game()
        
        # Verify that we called the expected methods
        assert mock_update.called
        assert mock_render.called
        assert mock_quit.called