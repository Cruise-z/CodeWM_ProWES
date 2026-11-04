"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can be
imported and used correctly without external dependencies.
"""

import sys
from typing import Tuple

# Import the core modules that should be available
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that all core modules can be imported and instantiated."""
    # Test importing and creating instances of core classes
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify instances were created
    assert game is not None
    assert snake is not None
    assert food is not None
    assert collision is not None


def test_basic_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at initial position (10, 10)
    snake = Snake(initial_position=(10, 10))
    
    # Get initial head position
    initial_head = snake.get_head()
    assert initial_head == (10, 10)
    
    # Move the snake
    snake.move()
    
    # After moving, head should be at (11, 10) since default direction is right
    new_head = snake.get_head()
    assert new_head == (11, 10)
    
    # Get full body
    body = snake.get_body()
    assert len(body) == 1
    assert body[0] == (11, 10)


def test_snake_growth():
    """Test snake growth functionality."""
    snake = Snake(initial_position=(10, 10))
    
    # Initially snake has one segment
    assert len(snake.get_body()) == 1
    
    # Grow the snake
    snake.grow()
    
    # Snake should now have two segments
    assert len(snake.get_body()) == 2
    
    # The new segment should be at the same position as the old tail
    tail = snake.get_body()[-1]
    assert tail == (10, 10)


def test_food_generation():
    """Test food generation functionality."""
    # Create food with a specific grid size
    grid_size = (20, 20)
    food = Food(grid_size=grid_size)
    
    # Get food position
    position = food.get_position()
    
    # Position should be within grid bounds
    x, y = position
    assert 0 <= x < grid_size[0]
    assert 0 <= y < grid_size[1]
    
    # Generate new food
    old_position = position
    food.generate_food()
    new_position = food.get_position()
    
    # New position should be different (though technically possible to be the same)
    # but we verify it's still within bounds
    x, y = new_position
    assert 0 <= x < grid_size[0]
    assert 0 <= y < grid_size[1]


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create snake and food
    snake = Snake(initial_position=(10, 10))
    food = Food(grid_size=(20, 20))
    
    # Set food position to same as snake head (for testing consumption)
    food.set_position((10, 10))
    
    # Check if food is consumed
    consumed = Collision.check_food_consumption(snake, food)
    assert consumed is True
    
    # Change food position to be different
    food.set_position((15, 15))
    
    # Check if food is consumed (should be False)
    consumed = Collision.check_food_consumption(snake, food)
    assert consumed is False
    
    # Test boundary collision - create snake at edge
    edge_snake = Snake(initial_position=(0, 10))
    
    # Check collision with left boundary
    collision = Collision.check_collision(edge_snake, food, (20, 20))
    assert collision is True


def test_game_initialization():
    """Test game initialization and basic properties."""
    grid_size = (15, 15)
    game = Game(grid_size=grid_size)
    
    # Check grid size
    assert game._grid_size == grid_size
    
    # Check that game starts not over
    assert game.is_game_over() is False
    
    # Check initial score
    assert game.get_score() == 0
    
    # Check that snake and food exist
    snake = game.get_snake()
    food = game.get_food()
    
    assert snake is not None
    assert food is not None


def test_game_flow_simulation():
    """Test a simulated game flow."""
    game = Game()
    
    # Simulate one game tick
    game._snake.move()
    
    # Check that snake moved
    head = game._snake.get_head()
    assert head == (11, 10)  # Should have moved right from (10, 10)
    
    # Check that no collision occurred yet
    assert game.is_game_over() is False
    
    # Check initial score
    assert game.get_score() == 0


if __name__ == "__main__":
    # Run all tests when script is executed directly
    test_runtime_wiring()
    test_basic_snake_movement()
    test_snake_growth()
    test_food_generation()
    test_collision_detection()
    test_game_initialization()
    test_game_flow_simulation()
    print("All tests passed!")