"""
Game orchestration module for the Python Snake Game.

This module manages the overall game lifecycle, including initializing
game components, running the main game loop, and handling game state
transitions such as win/lose conditions.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the game state and controls the game loop.
    
    This class manages the game's main components (snake, food, collision
    detection) and handles the game's execution flow.
    """

    def __init__(self, screen_size: Tuple[int, int] = (400, 400)):
        """
        Initialize the game with screen size and create game components.
        
        Args:
            screen_size: The dimensions of the game window (width, height)
        """
        self._screen_size = screen_size
        self._grid_size = (screen_size[0] // 20, screen_size[1] // 20)
        self._cell_size = 20
        
        # Initialize game components
        self._snake = Snake()
        self._food = Food(self._grid_size, self._cell_size)
        self._collision = Collision(self._grid_size, self._cell_size)
        
        # Game state
        self._game_over = False
        self._score = 0

    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, sets up the game window, and runs
        the game loop until the player quits or loses.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode(self._screen_size)
        pygame.display.set_caption("Python Snake Game")
        
        # Set up the clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle keyboard input for direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction((0, -self._cell_size))
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction((0, self._cell_size))
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction((-self._cell_size, 0))
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction((self._cell_size, 0))
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw(screen)
            
            # Control game speed
            clock.tick(10)  # 10 FPS
        
        # Clean up
        pygame.quit()

    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision checking, and
        food generation when needed.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (self._collision.check_collision_with_walls(self._snake) or
            self._collision.check_collision_with_self(self._snake)):
            self._game_over = True
            return
        
        # Check if snake ate food
        if self._collision.check_collision_with_food(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            # Generate new food
            self._food.generate_food()
            # Increase score
            self._score += 1

    def _draw(self, screen) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: The pygame surface to draw on
        """
        # Fill the screen with black
        screen.fill((0, 0, 0))
        
        # Draw snake segments
        for segment in self._snake.segments:
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                pygame.Rect(
                    segment[0] * self._cell_size,
                    segment[1] * self._cell_size,
                    self._cell_size,
                    self._cell_size
                )
            )
        
        # Draw food
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            pygame.Rect(
                self._food.position[0] * self._cell_size,
                self._food.position[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
        )
        
        # Update the display
        pygame.display.flip()