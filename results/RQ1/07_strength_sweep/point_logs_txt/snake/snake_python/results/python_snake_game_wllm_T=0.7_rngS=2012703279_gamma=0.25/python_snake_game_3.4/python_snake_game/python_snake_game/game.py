"""
Game orchestration module for the Python Snake Game.

This module manages the overall game lifecycle, including initializing
game components, running the main game loop, and handling game states.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the game state and manages the game loop.
    
    This class handles the coordination between the snake, food, and
    collision detection systems to create a complete game experience.
    """

    def __init__(self, screen_size: Tuple[int, int] = (400, 400), 
                 grid_size: Tuple[int, int] = (20, 20), 
                 cell_size: int = 20):
        """
        Initialize the game with screen and grid parameters.
        
        Args:
            screen_size: The dimensions of the game window (width, height)
            grid_size: The dimensions of the game grid (width, height)
            cell_size: The size of each cell in pixels
        """
        self._screen_size = screen_size
        self._grid_size = grid_size
        self._cell_size = cell_size
        
        # Initialize game components
        self._snake = Snake()
        self._food = Food(grid_size, cell_size)
        self._collision = Collision(grid_size, cell_size)
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode(screen_size)
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
        # Game state
        self._game_over = False
        self._score = 0

    def _handle_events(self) -> None:
        """
        Handle pygame events including user input.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                # Handle arrow key inputs for direction changes
                if event.key == pygame.K_UP:
                    self._snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction((1, 0))

    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (self._collision.check_collision_with_walls(self._snake) or
            self._collision.check_collision_with_self(self._snake)):
            self._game_over = True
            return
            
        # Check if snake ate food
        if self._collision.check_collision_with_food(self._snake, self._food):
            # Grow the snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1

    def _draw_game(self) -> None:
        """
        Draw the current game state to the screen.
        """
        # Clear screen
        self._screen.fill((0, 0, 0))  # Black background
        
        # Draw snake
        for segment in self._snake.segments:
            rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(self._screen, (0, 255, 0), rect)  # Green segments
            
        # Draw food
        food_rect = pygame.Rect(
            self._food.position[0] * self._cell_size,
            self._food.position[1] * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(self._screen, (255, 0, 0), food_rect)  # Red food
        
        # Update display
        pygame.display.flip()

    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game flow, updating game state and
        rendering the game until the game is over.
        """
        running = True
        while running and not self._game_over:
            self._handle_events()
            self._update_game_state()
            self._draw_game()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
        # Game over screen
        self._draw_game()
        pygame.display.flip()
        
        # Wait a bit before quitting
        pygame.time.wait(2000)
        
        # Clean up
        pygame.quit()
        
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            The current score
        """
        return self._score