"""
Game orchestration module for the Python Snake Game.

This module implements the Game class which manages the overall game lifecycle,
handles user input, updates game state, and renders the game components.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Manages the overall game state and lifecycle.
    
    This class orchestrates the snake movement, food generation,
    collision detection, and game rendering.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_size: int = 20, initial_speed: int = 10) -> None:
        """
        Initialize the game with screen dimensions and game settings.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_size: Size of each grid cell in pixels
            initial_speed: Initial speed of the snake in segments per second
        """
        # Initialize pygame display
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Game settings
        self.grid_size = grid_size
        self.initial_speed = initial_speed
        
        # Initialize game objects
        self.snake = Snake(segment_size=grid_size)
        self.food = Food(grid_size=grid_size, screen_width=screen_width, 
                        screen_height=screen_height)
        
        # Game state
        self.score = 0
        self.game_over = False
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        Processes keyboard events to change the snake's direction
        while preventing 180-degree turns.
        """
        keys = pygame.key.get_pressed()
        
        # Define direction mappings
        directions = {
            pygame.K_UP: (0, -self.grid_size),
            pygame.K_DOWN: (0, self.grid_size),
            pygame.K_LEFT: (-self.grid_size, 0),
            pygame.K_RIGHT: (self.grid_size, 0)
        }
        
        # Check for key presses and update direction accordingly
        for key, direction in directions.items():
            if keys[key]:
                self.snake.change_direction(direction)
                break  # Only process one direction per frame
    
    def update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision detection.
        
        Moves the snake, checks for collisions with food and self,
        and updates the score accordingly.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if Collision.check_food_collision(self.snake, self.food):
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
        # Check for self collision
        if Collision.check_self_collision(self.snake):
            self.game_over = True
    
    def render(self) -> None:
        """
        Render all game elements to the screen.
        
        Draws the snake, food, and score onto the game window.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake segments
        for segment in self.snake.segments:
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.grid_size, self.grid_size)
            )
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.grid_size, self.grid_size)
        )
        
        # Display score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Display game over message if needed
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(game_over_text, text_rect)
        
        # Update the display
        pygame.display.flip()
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Handles input, updates game state, renders the game, and manages
        the game's execution flow until the user quits or game ends.
        
        Returns:
            A string indicating the game result ("quit" or "game_over")
        """
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        running = False
                    elif event.key == pygame.K_r and self.game_over:
                        # Reset game state
                        self.snake.reset()
                        self.food.generate_food()
                        self.score = 0
                        self.game_over = False
            
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update_game_state()
            
            # Render everything
            self.render()
            
            # Control game speed
            self.clock.tick(self.initial_speed)
        
        return "quit" if not self.game_over else "game_over"