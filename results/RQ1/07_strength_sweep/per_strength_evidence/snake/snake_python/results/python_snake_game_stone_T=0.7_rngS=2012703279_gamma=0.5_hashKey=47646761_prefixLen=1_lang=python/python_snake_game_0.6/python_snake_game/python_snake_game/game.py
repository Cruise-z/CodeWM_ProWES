"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, user input processing,
and coordination between game entities like Snake, Food, and Collision.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game logic.
    
    This class manages the game state, processes user input,
    updates game objects, and handles game events.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the game with specified dimensions and settings.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            segment_size: Size of each snake segment and grid cell in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
        # Calculate grid dimensions based on screen size and segment size
        self.grid_width = screen_width // segment_size
        self.grid_height = screen_height // segment_size
        
        # Initialize game objects
        self.snake = Snake(
            initial_position=(screen_width // 2, screen_height // 2),
            segment_size=segment_size
        )
        self.food = Food(
            grid_width=self.grid_width,
            grid_height=self.grid_height,
            segment_size=segment_size
        )
        self.collision = Collision(
            screen_width=screen_width,
            screen_height=screen_height,
            segment_size=segment_size
        )
        
        # Game state variables
        self.score = 0
        self.game_over = False
        self.clock = pygame.time.Clock()
        
    def handle_input(self) -> None:
        """
        Process user input for controlling the snake.
        
        Handles keyboard input to change the snake's direction.
        Prevents 180-degree turns to avoid immediate self-collision.
        """
        keys = pygame.key.get_pressed()
        
        # Determine new direction based on pressed keys
        if keys[pygame.K_UP]:
            self.snake.change_direction((0, -1))
        elif keys[pygame.K_DOWN]:
            self.snake.change_direction((0, 1))
        elif keys[pygame.K_LEFT]:
            self.snake.change_direction((-1, 0))
        elif keys[pygame.K_RIGHT]:
            self.snake.change_direction((1, 0))
    
    def update(self) -> None:
        """
        Update game state for one frame.
        
        This method handles snake movement, collision detection,
        and food consumption logic.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Get updated head position
        head_position = self.snake.get_head_position()
        
        # Check for wall collisions
        if self.collision.check_wall_collision(head_position):
            self.game_over = True
            return
            
        # Check for self collisions
        body_positions = self.snake.get_body_positions()
        if self.collision.check_self_collision(head_position, body_positions):
            self.game_over = True
            return
            
        # Check for food collision
        food_position = self.food.get_position()
        if self.collision.check_food_collision(head_position, food_position):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
    
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Initializes the Pygame display and runs the game until
        the player quits or loses.
        
        Returns:
            String indicating the game result ("quit" or "game_over")
        """
        # Initialize Pygame display
        pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Main game loop
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    return "quit"
                    
            # Handle input
            self.handle_input()
            
            # Update game state
            self.update()
            
            # Draw everything
            self.draw()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
            # Check if game is over
            if self.game_over:
                # Display game over message (simple text for now)
                print(f"Game Over! Final Score: {self.score}")
                return "game_over"
                
        return "quit"
    
    def draw(self) -> None:
        """
        Draw all game elements on the screen.
        
        Renders the snake, food, and score on the game surface.
        """
        # Fill screen with black background
        screen = pygame.display.get_surface()
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_all_positions():
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()