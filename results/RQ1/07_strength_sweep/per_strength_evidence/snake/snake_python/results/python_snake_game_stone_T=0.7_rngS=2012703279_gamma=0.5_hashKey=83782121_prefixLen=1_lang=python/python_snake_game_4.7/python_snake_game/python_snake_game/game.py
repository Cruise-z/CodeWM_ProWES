"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that manages the game state and loop.
    
    This class handles the game lifecycle, including initialization,
    event processing, updating game state, and rendering.
    """

    def __init__(self, screen_width: int = 500, screen_height: int = 500):
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._cell_size = 10
        
        # Initialize pygame components
        pygame.init()
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(
            grid_width=screen_width // self._cell_size,
            grid_height=screen_height // self._cell_size
        )
        
        # Game state
        self._score = 0
        self._game_over = False
        self._font = pygame.font.Font(None, 36)

    def _handle_events(self) -> None:
        """
        Handle pygame events such as key presses and window close.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                # Handle arrow key inputs for direction changes
                if event.key == pygame.K_UP:
                    self._snake.change_direction("UP")
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction("DOWN")
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction("LEFT")
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction("RIGHT")

    def _update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision checking.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if Collision.check_food_collision(self._snake, self._food):
            self._snake.grow()
            self._score += 1
            self._food.generate_food(self._snake.segments)
        
        # Check for self collision
        if Collision.check_self_collision(self._snake):
            self._game_over = True

    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill the screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),  # Green color
                pygame.Rect(
                    segment[0] * self._cell_size,
                    segment[1] * self._cell_size,
                    self._cell_size,
                    self._cell_size
                )
            )
        
        # Draw the food
        if not self._food.is_eaten:
            pygame.draw.rect(
                self._screen,
                (255, 0, 0),  # Red color
                pygame.Rect(
                    self._food.position[0] * self._cell_size,
                    self._food.position[1] * self._cell_size,
                    self._cell_size,
                    self._cell_size
                )
            )
        
        # Display score
        score_text = self._font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Display game over message if needed
        if self._game_over:
            game_over_text = self._font.render("Game Over! Press R to restart or Q to quit", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._screen_width // 2, self._screen_height // 2))
            self._screen.blit(game_over_text, text_rect)
        
        # Update the display
        pygame.display.flip()

    def _handle_game_over_input(self) -> None:
        """
        Handle input during game over state.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_r:
                    # Restart the game
                    self._restart_game()
                elif event.key == pygame.K_q:
                    # Quit the game
                    self._game_over = True

    def _restart_game(self) -> None:
        """
        Reset the game state to start a new game.
        """
        self._snake = Snake()
        self._food = Food(
            grid_width=self._screen_width // self._cell_size,
            grid_height=self._screen_height // self._cell_size
        )
        self._score = 0
        self._game_over = False

    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution flow, handling events,
        updating game state, and rendering the display.
        """
        running = True
        while running:
            if self._game_over:
                self._handle_game_over_input()
            else:
                self._handle_events()
                self._update_game_state()
            
            self._render()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
            # Check if user wants to quit
            if self._game_over and not self._game_over:
                running = False