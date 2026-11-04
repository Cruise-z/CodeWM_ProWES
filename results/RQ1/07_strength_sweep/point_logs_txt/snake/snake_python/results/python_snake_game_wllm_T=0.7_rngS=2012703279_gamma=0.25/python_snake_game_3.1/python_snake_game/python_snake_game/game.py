"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and manages the game state,
including snake movement, food generation, and collision detection.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the game logic and manages game state.
    
    This class handles the main game loop, user input, updating game objects,
    and determining game outcomes.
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
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(grid_size, cell_size)
        self._collision = Collision(grid_size, cell_size)
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode(screen_size)
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
        # Game constants
        self._speed = 10  # Frames per second

    def _handle_events(self) -> None:
        """
        Handle user input events.
        
        Processes keyboard input to change snake direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self._snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction((1, 0))

    def _update(self) -> None:
        """
        Update game state.
        
        Moves the snake, checks for collisions, and handles food consumption.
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
            self._snake.grow()
            self._food.generate_food()
            self._score += 1

    def _draw(self) -> None:
        """
        Draw all game elements on the screen.
        """
        # Fill the screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(self._screen, (0, 255, 0), rect)
            
        # Draw food
        food_rect = pygame.Rect(
            self._food.position[0] * self._cell_size,
            self._food.position[1] * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(self._screen, (255, 0, 0), food_rect)
        
        # Update display
        pygame.display.flip()

    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game flow, including event handling,
        updating game state, and rendering the display.
        """
        running = True
        while running and not self._game_over:
            self._handle_events()
            self._update()
            self._draw()
            self._clock.tick(self._speed)
            
        # Game over screen
        if self._game_over:
            font = pygame.font.Font(None, 36)
            text = font.render(f"Game Over! Score: {self._score}", True, (255, 255, 255))
            text_rect = text.get_rect(center=(self._screen_size[0]//2, self._screen_size[1]//2))
            self._screen.blit(text, text_rect)
            pygame.display.flip()
            
            # Wait for user to close the window
            waiting = True
            while waiting:
                for event in pygame.event.get():
                    if event.type == pygame.QUIT:
                        waiting = False
                        running = False
                        
        # Clean up
        pygame.quit()