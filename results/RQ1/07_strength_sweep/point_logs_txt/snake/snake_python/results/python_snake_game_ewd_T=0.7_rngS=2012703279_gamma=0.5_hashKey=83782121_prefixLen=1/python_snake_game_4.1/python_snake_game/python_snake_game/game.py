"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that manages the game state and execution flow.
    
    This class orchestrates the game loop, handles user input, updates game state,
    and manages rendering.
    """

    def __init__(self, screen_width: int = 500, screen_height: int = 500):
        """
        Initialize the game with screen dimensions.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._cell_size = 10  # Size of each grid cell in pixels
        self._grid_width = screen_width // self._cell_size
        self._grid_height = screen_height // self._cell_size
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(self._grid_width, self._grid_height)
        self._collision = Collision(self._grid_width, self._grid_height)
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
        # Game state
        self._game_over = False
        self._score = 0

    def _handle_input(self) -> None:
        """
        Handle user input events.
        
        Processes keyboard input to change snake direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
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
        
        This method handles the core game logic such as moving the snake,
        checking for collisions, and generating new food when needed.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        collision_type = self._collision.check_collision(self._snake, self._food)
        
        # Handle different collision types
        if collision_type == "BOUNDARY" or collision_type == "SELF":
            self._game_over = True
        elif collision_type == "FOOD":
            # Grow the snake and generate new food
            self._snake.grow()
            self._score += 1
            self._food.generate_food(self._snake.segments)

    def _render(self) -> None:
        """
        Render the game state to the screen.
        
        Draws the snake, food, and score onto the game window.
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
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()

    def run_game(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, handling input, updating state,
        rendering graphics, and managing the game's lifecycle.
        """
        running = True
        while running and not self._game_over:
            self._handle_input()
            self._update_game_state()
            self._render()
            self._clock.tick(10)  # Control game speed (10 FPS)
            
            # Check if user wants to quit
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
        # If game is over, display game over message
        if self._game_over:
            font = pygame.font.Font(None, 72)
            game_over_text = font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._screen_width//2, self._screen_height//2))
            self._screen.blit(game_over_text, text_rect)
            pygame.display.flip()
            
            # Wait a bit before quitting
            pygame.time.wait(2000)