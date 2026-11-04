"""
Game orchestration module for the Python Snake Game.

This module contains the Game class which orchestrates the game lifecycle,
managing the snake, food, and collision detection.
"""

import pygame
from typing import Optional, Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the game lifecycle, managing snake movement, food generation,
    and collision detection.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20), 
                 initial_snake_position: Tuple[int, int] = (10, 10)):
        """
        Initialize the game with grid size and initial snake position.
        
        Args:
            grid_size: The dimensions of the game grid as (width, height).
            initial_snake_position: The starting position of the snake head.
        """
        self._grid_size = grid_size
        self._snake = Snake(initial_snake_position)
        self._food = Food(grid_size)
        self._collision = Collision()
        self._score = 0
        self._game_over = False
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode((grid_size[0] * 20, grid_size[1] * 20))
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()

    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if unsuccessful.
        """
        try:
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
            
            pygame.quit()
            return "Game completed successfully"
        except Exception as e:
            print(f"Error during game execution: {e}")
            pygame.quit()
            return None

    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for changing snake direction.
        
        Args:
            key: The pressed key code.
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
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions with food
        if self._snake.head == self._food.position:
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
        
        # Check for collisions with itself
        if self._collision.check_collision(self._snake.head, self._snake.body[1:]):
            self._game_over = True
        
        # Check for collisions with walls (assuming grid boundaries)
        head_x, head_y = self._snake.head
        if (head_x < 0 or head_x >= self._grid_size[0] or 
            head_y < 0 or head_y >= self._grid_size[1]):
            self._game_over = True

    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        self._screen.fill((0, 0, 0))  # Clear screen with black
        
        # Draw snake
        for segment in self._snake.body:
            pygame.draw.rect(self._screen, (0, 255, 0), 
                           (segment[0] * 20, segment[1] * 20, 20, 20))
        
        # Draw food
        pygame.draw.rect(self._screen, (255, 0, 0), 
                       (self._food.position[0] * 20, self._food.position[1] * 20, 20, 20))
        
        pygame.display.flip()  # Update the display