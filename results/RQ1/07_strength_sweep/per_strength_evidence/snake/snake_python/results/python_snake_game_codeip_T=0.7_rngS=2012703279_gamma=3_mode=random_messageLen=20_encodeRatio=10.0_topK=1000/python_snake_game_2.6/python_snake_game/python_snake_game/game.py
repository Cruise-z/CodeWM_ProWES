"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Optional, Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the game loop and manages game state.
    
    This class handles the initialization of game components, the main game loop,
    user input processing, and game state management including win/lose conditions.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 initial_snake_position: Tuple[int, int] = (10, 10)):
        """
        Initialize the game with specified grid size and initial snake position.
        
        Args:
            grid_size: The dimensions of the game grid as (width, height).
            initial_snake_position: The starting position of the snake head as (x, y).
        """
        self._grid_size = grid_size
        self._snake = Snake(initial_snake_position)
        self._food = Food(grid_size)
        self._collision = Collision(grid_size)
        self._game_over = False
        self._score = 0
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode((grid_size[0] * 20, grid_size[1] * 20))
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()

    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score of the game.
        """
        return self._score

    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: "win" if player wins, "lose" if player loses, 
                          None if game exits unexpectedly.
        """
        # Generate initial food
        self._food.generate_food(self._snake.body)
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(10)
        
        # Clean up pygame
        pygame.quit()
        
        # Return game result
        if self._game_over:
            if self._score > 0:
                return "win"
            else:
                return "lose"
        else:
            return None

    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Args:
            key: The pygame key code pressed by the user.
        """
        if key == pygame.K_UP:
            self._snake.change_direction((0, -1))
        elif key == pygame.K_DOWN:
            self._snake.change_direction((0, 1))
        elif key == pygame.K_LEFT:
            self._snake.change_direction((-1, 0))
        elif key == pygame.K_RIGHT:
            self._snake.change_direction((1, 0))

    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, food consumption, collision detection,
        and game over conditions.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for food consumption
        if self._collision.check_food_consumption(self._snake, self._food):
            self._snake.grow()
            self._food.consume()
            self._score += 1
            # Generate new food
            self._food.generate_food(self._snake.body)
        
        # Check for collisions
        if (self._collision.check_collision_with_self(self._snake) or
            self._collision.check_collision_with_boundary(self._snake)):
            self._game_over = True

    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill the screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.body:
            pygame.draw.rect(
                self._screen, 
                (0, 255, 0), 
                pygame.Rect(segment[0] * 20, segment[1] * 20, 20, 20)
            )
        
        # Draw food
        if not self._food.is_eaten:
            pygame.draw.rect(
                self._screen, 
                (255, 0, 0), 
                pygame.Rect(self._food.position[0] * 20, self._food.position[1] * 20, 20, 20)
            )
        
        # Update display
        pygame.display.flip()