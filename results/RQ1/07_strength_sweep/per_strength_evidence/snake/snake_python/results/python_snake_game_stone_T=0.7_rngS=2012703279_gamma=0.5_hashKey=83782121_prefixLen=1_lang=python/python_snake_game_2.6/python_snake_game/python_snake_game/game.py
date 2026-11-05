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
    Main game class that orchestrates the snake game.
    
    This class manages the game loop, user input handling, game state updates,
    and rendering of game components.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_size: int = 20, initial_speed: int = 10) -> None:
        """
        Initialize the game with screen dimensions and settings.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_size: Size of each grid cell in pixels
            initial_speed: Initial speed of the snake in segments per second
        """
        # Screen settings
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_size = grid_size
        
        # Game settings
        self.initial_speed = initial_speed
        self.score = 0
        
        # Initialize game objects
        self.snake = Snake(segment_size=grid_size)
        self.food = Food(grid_size=grid_size, screen_width=screen_width, 
                        screen_height=screen_height)
        self.collision = Collision(grid_size=grid_size)
        
        # Game state
        self.running = False
        self.game_over = False
        
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        
    def handle_input(self) -> None:
        """
        Handle user input for controlling the snake.
        
        Processes keyboard events to change the snake's direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if not self.game_over:
                    # Handle arrow key inputs
                    if event.key == pygame.K_UP:
                        self.snake.change_direction((0, -self.grid_size))
                    elif event.key == pygame.K_DOWN:
                        self.snake.change_direction((0, self.grid_size))
                    elif event.key == pygame.K_LEFT:
                        self.snake.change_direction((-self.grid_size, 0))
                    elif event.key == pygame.K_RIGHT:
                        self.snake.change_direction((self.grid_size, 0))
                else:
                    # Restart game on spacebar after game over
                    if event.key == pygame.K_SPACE:
                        self.restart_game()
    
    def update_game_state(self) -> None:
        """
        Update the game state including snake movement and collision detection.
        
        This method handles the core game logic such as:
        - Moving the snake
        - Checking for collisions
        - Handling food consumption
        - Updating score
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        snake_head = self.snake.head
        snake_segments = self.snake.segments
        food_position = self.food.get_position()
        
        # Check wall collision
        if self.collision.check_wall_collision(
            snake_head, self.screen_width, self.screen_height
        ):
            self.game_over = True
            return
            
        # Check self collision
        if self.collision.check_self_collision(snake_segments):
            self.game_over = True
            return
            
        # Check food collision
        if self.collision.check_collision(snake_segments, food_position):
            # Grow snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 1
    
    def render(self) -> None:
        """
        Render all game elements to the screen.
        
        Draws the snake, food, and score onto the game window.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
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
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self.game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            restart_font = pygame.font.Font(None, 36)
            restart_text = restart_font.render("Press SPACE to restart", True, (255, 255, 255))
            
            # Center the text on screen
            game_over_rect = game_over_text.get_rect(center=(self.screen_width//2, self.screen_height//2 - 20))
            restart_rect = restart_text.get_rect(center=(self.screen_width//2, self.screen_height//2 + 20))
            
            self.screen.blit(game_over_text, game_over_rect)
            self.screen.blit(restart_text, restart_rect)
        
        # Update the display
        pygame.display.flip()
    
    def restart_game(self) -> None:
        """
        Reset the game state to start a new game.
        """
        self.snake.reset()
        self.food.generate_food()
        self.score = 0
        self.game_over = False
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the game execution flow, including input handling,
        updating game state, rendering, and timing.
        
        Returns:
            A string indicating the result of the game run
        """
        # Initialize pygame clock for frame rate control
        clock = pygame.time.Clock()
        
        # Start the game loop
        self.running = True
        while self.running:
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update_game_state()
            
            # Render everything
            self.render()
            
            # Control game speed
            clock.tick(self.initial_speed)
        
        return "Game exited normally"