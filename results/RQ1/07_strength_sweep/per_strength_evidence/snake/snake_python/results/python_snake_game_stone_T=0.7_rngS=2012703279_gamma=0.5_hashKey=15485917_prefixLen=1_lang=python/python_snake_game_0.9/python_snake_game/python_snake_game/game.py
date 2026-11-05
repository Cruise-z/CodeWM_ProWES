"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple, Optional
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game logic.
    
    This class manages the game state, handles user input, updates game objects,
    and determines game outcomes such as collisions and win/lose conditions.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._segment_size = 20
        
        # Calculate grid dimensions based on screen size and segment size
        self._grid_width = screen_width // self._segment_size
        self._grid_height = screen_height // self._segment_size
        
        # Initialize game objects
        self._snake = Snake(
            initial_position=(self._grid_width // 2 * self._segment_size,
                             self._grid_height // 2 * self._segment_size),
            segment_size=self._segment_size
        )
        self._food = Food(
            grid_width=self._grid_width,
            grid_height=self._grid_height,
            segment_size=self._segment_size
        )
        
        # Game state variables
        self._game_over = False
        self._score = 0
        self._clock = pygame.time.Clock()
        
        # Initialize Pygame display
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode((screen_width, screen_height))

    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method handles the primary game execution flow including:
        - Processing user input
        - Updating game state
        - Rendering graphics
        - Checking for game over conditions
        """
        # Initialize Pygame
        pygame.init()
        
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
            
            # Render everything
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
        
        # Cleanup
        pygame.quit()

    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Args:
            key: The pressed key code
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
        Update game state for one frame.
        
        This method handles:
        - Moving the snake
        - Checking for collisions
        - Handling food consumption
        - Updating score
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (Collision.check_boundary_collision(self._snake, self._screen_width, self._screen_height) or
            Collision.check_self_collision(self._snake)):
            self._game_over = True
            return
        
        # Check if snake ate food
        if Collision.check_food_collision(self._snake, self._food):
            # Grow snake and generate new food
            self._snake.grow()
            self._food.generate_food()
            self._score += 1

    def _render(self) -> None:
        """
        Render the current game state to the screen.
        
        This method draws:
        - The snake
        - The food
        - The score
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
        
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self._segment_size, self._segment_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()